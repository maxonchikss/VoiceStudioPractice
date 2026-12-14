package com.mirea.voicestudiopractice.domain;
import com.mirea.voicestudiopractice.core.Entity;

public class Take extends Entity {
    private long lineId;
    private int number;

    public Take(long id, long lineId, int number, String status) {
        super(id);
        this.lineId = lineId;
        this.number = number;
        this.status = status;
    }
    public long getLineId() { return lineId; }
    @Override public String getEntityType() { return "Take"; }
}