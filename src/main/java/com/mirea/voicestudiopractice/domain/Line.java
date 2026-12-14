package com.mirea.voicestudiopractice.domain;
import com.mirea.voicestudiopractice.core.Entity;

public class Line extends Entity {
    private long roleId;
    private String text;
    private int version;

    public Line(long id, long roleId, String text) {
        super(id);
        this.roleId = roleId;
        this.text = text;
        this.version = 1;
    }
    public void setText(String text) { this.text = text; }
    public int getVersion() { return version; }
    public void incrementVersion() { this.version++; }
    public long getRoleId() { return roleId; }
    @Override public String getEntityType() { return "Line"; }
}