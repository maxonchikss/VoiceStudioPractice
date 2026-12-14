package com.mirea.voicestudiopractice;

import com.mirea.voicestudiopractice.core.*;
import com.mirea.voicestudiopractice.domain.*;
import com.mirea.voicestudiopractice.participants.*;
import com.mirea.voicestudiopractice.services.*;
import java.util.*;

public class VoiceStudioPracticeApplication {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация работы ООП-реализации ===");
        VoiceStudioService service = new VoiceStudioServiceImpl();

        Line line = new Line(1, 101, "Привет");
        service.registerLine(line);
        line.setText("Привет, путник!");
        service.registerLine(line);
        System.out.println("[2.4.1] Версия реплики: " + line.getVersion());

        List<Participant> actors = Arrays.asList(
                new VoiceDirector(10, "Иванов"),
                new SoundEngineer(11, "Петров")
        );
        Map<Long, Long> cast = service.assignActors(Arrays.asList(1L, 2L), actors);
        System.out.println("[2.4.2] Назначение: " + cast);

        Defect d1 = new Defect(1, 1, 5, 1, 1);
        Defect d2 = new Defect(2, 1, 2, 2, 2);
        service.prioritizeDefects(Arrays.asList(d1, d2));
        System.out.println("[2.4.4] Топ дефект ID: " + d1.getId());

        List<Take> takes = Arrays.asList(new Take(100, 1, 1, "approved"));
        System.out.println("[2.4.3] Пакет (без дефектов): " + service.formPackage(takes, new ArrayList<>()).orElse("ОТКАЗ"));
        System.out.println("[2.4.3] Пакет (с дефектом): " + service.formPackage(takes, Arrays.asList(d1)).orElse("ОТКАЗ"));

        Repository<Ticket> ticketRepo = new InMemoryRepository<>();
        Repository<Update> updateRepo = new InMemoryRepository<>();
        ticketRepo.save(new Ticket(500, "Заказчик"));
        service.processTicket(500, ticketRepo, updateRepo);
        System.out.println("[2.4.5] Статус обращения: " + ticketRepo.findById(500).get().getStatus());
    }
}