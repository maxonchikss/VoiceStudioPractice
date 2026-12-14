package com.mirea.voicestudiopractice.services;
import com.mirea.voicestudiopractice.core.Participant;
import com.mirea.voicestudiopractice.domain.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface VoiceStudioService {
    Line registerLine(Line line);
    Map<Long, Long> assignActors(List<Long> roleIds, List<Participant> actors);
    Optional<String> formPackage(List<Take> takes, List<Defect> defects);
    List<Defect> prioritizeDefects(List<Defect> defects);
    Optional<Update> processTicket(long ticketId, Repository<Ticket> ticketRepo, Repository<Update> updateRepo);
}