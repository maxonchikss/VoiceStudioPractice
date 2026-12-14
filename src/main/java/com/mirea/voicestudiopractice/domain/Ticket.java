package com.mirea.voicestudiopractice.domain;
import com.mirea.voicestudiopractice.core.Entity;

public class Ticket extends Entity {
    private String customer;
    public Ticket(long id, String customer) { super(id); this.customer = customer; }
    @Override public String getEntityType() { return "Ticket"; }
}