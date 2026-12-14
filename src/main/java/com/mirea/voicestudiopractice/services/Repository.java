package com.mirea.voicestudiopractice.services;
import com.mirea.voicestudiopractice.core.Entity;
import java.util.List;
import java.util.Optional;

public interface Repository<T extends Entity> {
    void save(T entity);
    Optional<T> findById(long id);
    List<T> findAll();
    void clear();
}