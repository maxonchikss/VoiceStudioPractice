package com.mirea.voicestudiopractice.participants;
import com.mirea.voicestudiopractice.core.Participant;

public class VoiceDirector extends Participant {
    public VoiceDirector(long id, String name) { super(id, name); }
    @Override public String getRoleDescription() { return "Режиссёр озвучивания"; }
}