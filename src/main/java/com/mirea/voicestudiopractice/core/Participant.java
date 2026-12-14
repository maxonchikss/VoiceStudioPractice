package com.mirea.voicestudiopractice.core;

public abstract class Participant {
    protected long id;
    protected String fullName;
    protected int currentLoad;

    public Participant(long id, String fullName) {
        this.id = id;
        this.fullName = fullName;
        this.currentLoad = 0;
    }

    public long getId() { return id; }
    public int getCurrentLoad() { return currentLoad; }
    public void incrementLoad() { this.currentLoad++; }
    public abstract String getRoleDescription();
}