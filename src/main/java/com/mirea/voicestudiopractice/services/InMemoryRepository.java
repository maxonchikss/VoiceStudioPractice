package com.mirea.voicestudiopractice.services;
import com.mirea.voicestudiopractice.core.Entity;
import java.util.*;

public class InMemoryRepository<T extends Entity> implements Repository<T> {
    private final Map<Long, T> storage = new HashMap<>();
    @Override public void save(T entity) { storage.put(entity.getId(), entity); }
    @Override public Optional<T> findById(long id) { return Optional.ofNullable(storage.get(id)); }
    @Override public List<T> findAll() { return new ArrayList<>(storage.values()); }
    @Override public void clear() { storage.clear(); }
}