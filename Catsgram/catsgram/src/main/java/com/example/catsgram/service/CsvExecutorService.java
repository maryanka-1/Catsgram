package com.example.catsgram.service;

import com.example.catsgram.service.mapper.CsvMapper;
import com.example.catsgram.service.saver.EntitySaver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class CsvExecutorService<T> {
    private final BlockingQueue<T> queue = new LinkedBlockingQueue<>(100);

    public void execute(CsvMapper<T> mapper, EntitySaver<T> saver, String file, T poisonPill) throws InterruptedException {
        if (poisonPill == null) {
            throw new IllegalArgumentException("неверный параметр");
        }
        ExecutorService executor = Executors.newFixedThreadPool(2);//изменить на 5
        var readerFuture = executor.submit(() -> { //на 4 тредах
            readCsv(mapper, file, poisonPill);
        });

        var writerFuture = executor.submit(() -> {
            writeToDB(saver, poisonPill);
        });

        try {
            readerFuture.get();
            writerFuture.get();
        } catch (ExecutionException e) {
            throw new RuntimeException("Import failed, exception: ", e.getCause());
        } finally {
            executor.shutdown();
            executor.awaitTermination(30, TimeUnit.SECONDS);
        }
    }


    private void readCsv(CsvMapper<T> mapper, String file, T poisonPill) {//цикл добавить
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                T entity = mapper.map(line);
                queue.put(entity);
            }
        } catch (IOException | InterruptedException e) {
            log.error("Ошибка чтения файла: {}", e.getMessage());
        } finally {
            try {
                queue.put(poisonPill);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void writeToDB(EntitySaver<T> saver, T poisonPill) {
        List<T> batch = new ArrayList<>(50);

        try {
            while (true) {
                T entity = queue.take();
                if (entity == poisonPill) {
                    flush(batch, saver);
                }
                batch.add(entity);
                if (batch.size() >= 50) {
                    flush(batch, saver);
                }
            }
        } catch (InterruptedException e) {
            log.error("Не корректный пользователь: {}", e.getMessage());
        } catch (Exception e) {
            batch.clear();
        }
    }

    private void flush(List<T> batch, EntitySaver<T> saver) {
        if (batch.isEmpty()) {
            return;
        }
        try {
            saver.saveBatch(batch);//добавить repo.saveAll
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            batch.clear();
        }

    }

}
