package com.mirea.voicestudiopractice.services;
import com.mirea.voicestudiopractice.core.Participant;
import com.mirea.voicestudiopractice.domain.*;
import java.util.*;
import java.util.stream.Collectors;

public class VoiceStudioServiceImpl implements VoiceStudioService {
    @Override
    public Line registerLine(Line line) {
        if (line.getVersion() > 0) line.incrementVersion();
        return line;
    }

    @Override
    public Map<Long, Long> assignActors(List<Long> roleIds, List<Participant> actors) {
        Map<Long, Long> assignments = new HashMap<>();
        List<Participant> sortedActors = new ArrayList<>(actors);
        sortedActors.sort(Comparator.comparingInt(Participant::getCurrentLoad));

        for (Long roleId : roleIds) {
            if (!sortedActors.isEmpty()) {
                Participant chosen = sortedActors.get(0);
                assignments.put(roleId, chosen.getId());
                chosen.incrementLoad();
                sortedActors.sort(Comparator.comparingInt(Participant::getCurrentLoad));
            } else {
                assignments.put(roleId, null);
            }
        }
        return assignments;
    }

    @Override
    public Optional<String> formPackage(List<Take> takes, List<Defect> defects) {
        boolean hasCritical = defects.stream().anyMatch(d -> d.getStatus().equals("open") && d.getSeverity() >= 4);
        if (hasCritical) return Optional.empty();
        List<Take> approved = takes.stream().filter(t -> t.getStatus().equals("approved")).collect(Collectors.toList());
        if (approved.isEmpty()) return Optional.empty();
        return Optional.of("Package v1.0 with " + approved.size() + " assets");
    }

    @Override
    public List<Defect> prioritizeDefects(List<Defect> defects) {
        for (Defect d : defects) {
            d.setPriority(3 * d.getSeverity() + 2 * d.getFrequency() + d.getImpact());
        }
        defects.sort((d1, d2) -> Integer.compare(d2.getPriority(), d1.getPriority()));
        return defects;
    }

    @Override
    public Optional<Update> processTicket(long ticketId, Repository<Ticket> ticketRepo, Repository<Update> updateRepo) {
        Optional<Ticket> ticketOpt = ticketRepo.findById(ticketId);
        if (ticketOpt.isEmpty()) return Optional.empty();
        Ticket ticket = ticketOpt.get();
        ticket.setStatus("in_work");
        Update update = new Update(System.currentTimeMillis(), ticketId);
        updateRepo.save(update);
        return Optional.of(update);
    }
}