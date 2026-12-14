package com.mirea.voicestudiopractice.participants;
import com.mirea.voicestudiopractice.core.Participant;

public class QaAudioEngineer extends Participant {
    public QaAudioEngineer(long id, String name) { super(id, name); }
    @Override public String getRoleDescription() { return "QA-инженер аудио"; }
}