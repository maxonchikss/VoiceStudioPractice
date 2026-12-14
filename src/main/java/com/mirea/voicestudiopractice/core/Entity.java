package com.mirea.voicestudiopractice.core;

import java.time.LocalDateTime;

public abstract class Entity {
    protected long id;
    protected LocalDateTime createdAt;
    protected String status;

    public Entity(long id) {
        this.id = id;
        this.createdAt = LocalDateTime.now();
        this.status = "new";
    }

    public long getId() { return id; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public abstract String getEntityType();
}