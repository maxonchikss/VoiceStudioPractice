package com.mirea.voicestudiopractice.domain;
import com.mirea.voicestudiopractice.core.Entity;

public class Update extends Entity {
    private long ticketId;
    public Update(long id, long ticketId) { super(id); this.ticketId = ticketId; }
    public long getTicketId() { return ticketId; }
    @Override public String getEntityType() { return "Update"; }
}