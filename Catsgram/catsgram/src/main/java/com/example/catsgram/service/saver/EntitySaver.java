package com.example.catsgram.service.saver;

import java.util.List;

public interface EntitySaver<T> {
    void add(T entity);

    void saveBatch(List<T> batch);
}
