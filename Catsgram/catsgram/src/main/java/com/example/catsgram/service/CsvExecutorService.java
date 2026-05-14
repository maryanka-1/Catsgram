package com.example.catsgram.service;

import com.example.catsgram.service.mapper.CsvMapper;
import com.example.catsgram.service.saver.EntitySaver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;

@Service
@Slf4j
@RequiredArgsConstructor
public class CsvExecutorService<T> {
    private final BlockingQueue<T> queue = new LinkedBlockingQueue<>(100);
    private final int capacity = 50;

    public void execute(CsvMapper<T> mapper, EntitySaver<T> saver, String file, T poisonPill) throws InterruptedException, IOException {
        AtomicLong totalSave = new AtomicLong();
        AtomicLong totalRead = new AtomicLong();

        List<String> allLines = Files.readAllLines(Path.of(file));
        List<String> lines = allLines.subList(1, allLines.size());
        int totalLines = lines.size();
        int readerThreads = 4;
        int chunkSize = totalLines / readerThreads;
        AtomicInteger poisonPillsReceived = new AtomicInteger(0);

        if (poisonPill == null) {
            throw new IllegalArgumentException("неверный параметр");
        }

        ExecutorService executor = Executors.newFixedThreadPool(readerThreads + 1);
        for (int i = 0; i < readerThreads; i++) {
            int start = i * chunkSize;
            int end = (i == readerThreads - 1) ? totalLines : (i + 1) * chunkSize;
            executor.submit(() -> {
                String threadName = Thread.currentThread().getName();
                log.info("{} reader started (lines {}-{})", threadName, start, end);

                try {

                    for (int j = start; j < end; j++) {
                        String line = lines.get(j);
                        log.debug("{} mapping line: {}", threadName, line);

                        T entity = mapper.map(line);

                        log.debug("{} mapped to: {}", threadName, entity);

                        queue.put(entity);
                    }
                    log.info("{} reader finished, read {} lines", threadName, end - start);

                } catch (InterruptedException e) {
                    log.error("{} interrupted", threadName);
                    Thread.currentThread().interrupt();
                } catch (Exception e) {
                    log.error("{} error mapping line: {}", threadName, e.getMessage(), e);
                } finally {
                    try {
                        queue.put(poisonPill);
                        log.info("{} send PoisonPill", threadName);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            });
        }
        executor.submit(() -> {
            List<T> batch = new ArrayList<>(capacity);
            String threadName = Thread.currentThread().getName();
            log.info("{} writer started", threadName);
            try {
                while (poisonPillsReceived.get() < readerThreads) {
                    T entity = queue.poll(1, TimeUnit.SECONDS);
//                    Thread.sleep(1000);
//                    T entity = queue.take();
                    if (entity == null) {
                        if (!batch.isEmpty()) {
                            flush(batch, saver, threadName, totalSave);
                        }
                        continue;
                    }
                    if (entity == poisonPill) {
                        poisonPillsReceived.incrementAndGet();
                        log.info("{} received PoisonPill", threadName);
                        if (!batch.isEmpty()) {
                            flush(batch, saver, threadName, totalSave);
                        }
                        batch = new ArrayList<>(capacity);
                        if (poisonPillsReceived.get() >= readerThreads) {
                            break;
                        }
                        continue;
                    }
                    batch.add(entity);
                    if (batch.size() >= capacity) {
                        flush(batch, saver, threadName, totalSave);
                    }
                }
                log.info("{} writer finished", threadName);

            } catch (InterruptedException e) {
                log.error("Не корректный пользователь: {}", e.getMessage());
            } catch (Exception e) {
                batch.clear();
            }
        });

//        executor.shutdown();
//        executor.awaitTermination(60, TimeUnit.SECONDS);
        log.info("Import finished successful");

        CompletableFuture<Integer> cf = CompletableFuture.supplyAsync(() -> 5, executor).thenApply(x -> x * 2).exceptionally(e -> 0);
        CompletableFuture<String> user = CompletableFuture
                .supplyAsync(() -> block("User"), executor)
                .orTimeout(2, TimeUnit.SECONDS)
                .exceptionally(e -> "failed user");

        CompletableFuture<String> post = CompletableFuture
                .supplyAsync(() -> block("Post"), executor)
                .orTimeout(2, TimeUnit.SECONDS)
                .exceptionally(e -> "failed");
        CompletableFuture<String> comments = CompletableFuture
                .supplyAsync(() -> block("Comments"), executor)
                .orTimeout(2, TimeUnit.SECONDS)
                .exceptionally(e -> "failed");

        cf.thenAccept(a -> System.out.println(a));
        CompletableFuture<String> result = CompletableFuture.allOf(user, post, comments)
                .thenApply(v -> {
                    return "result: " + user.join() + post.join() + comments.join();
                });

        try {
            System.out.println(result.get());
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }


    }

    public String block(String var) {
        try {
            Thread.sleep(400);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return var + " ok " + Thread.currentThread().getName();

    }

    private void flush(List<T> batch, EntitySaver<T> saver, String threadName, AtomicLong totalSave) {
        if (batch.isEmpty()) {
            return;
        }
        try {
            saver.saveBatch(batch);
            totalSave.addAndGet(batch.size());
            log.info("{} saved batch of {}, total saved: {}", threadName, capacity, totalSave.get());
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            batch.clear();
        }

    }

}
