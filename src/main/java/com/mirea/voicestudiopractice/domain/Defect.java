package com.mirea.voicestudiopractice.domain;
import com.mirea.voicestudiopractice.core.Entity;

public class Defect extends Entity {
    private long lineId;
    private int severity;
    private int frequency;
    private int impact;
    private int priority;

    public Defect(long id, long lineId, int severity, int frequency, int impact) {
        super(id);
        this.lineId = lineId;
        this.severity = severity;
        this.frequency = frequency;
        this.impact = impact;
        this.priority = 0;
        this.status = "open";
    }
    public int getSeverity() { return severity; }
    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
    public int getFrequency() { return frequency; }
    public int getImpact() { return impact; }
    @Override public String getEntityType() { return "Defect"; }
}