package com.mirea.voicestudiopractice.participants;
import com.mirea.voicestudiopractice.core.Participant;

public class SoundEngineer extends Participant {
    public SoundEngineer(long id, String name) { super(id, name); }
    @Override public String getRoleDescription() { return "Звукорежиссёр"; }
}