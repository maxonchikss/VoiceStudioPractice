import com.mirea.voicestudiopractice.core.*;
import com.mirea.voicestudiopractice.domain.*;
import com.mirea.voicestudiopractice.participants.*;
import com.mirea.voicestudiopractice.services.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class VoiceStudioServiceTest {
    private VoiceStudioService service;
    private Repository<Ticket> ticketRepo;
    private Repository<Update> updateRepo;

    @BeforeEach
    void setUp() {
        service = new VoiceStudioServiceImpl();
        ticketRepo = new InMemoryRepository<>();
        updateRepo = new InMemoryRepository<>();
    }

    @Test void testLineVersionIncrement() {
        Line line = new Line(1, 1, "text");
        service.registerLine(line);
        assertEquals(2, line.getVersion());
    }

    @Test void testAssignActorsBalancesLoad() {
        Participant p1 = new VoiceDirector(1, "A");
        Participant p2 = new VoiceDirector(2, "B");
        p1.incrementLoad(); p1.incrementLoad();
        Map<Long, Long> res = service.assignActors(Arrays.asList(10L, 20L), Arrays.asList(p1, p2));
        assertEquals(2L, res.get(10L));
        assertEquals(1L, res.get(20L));
    }

    @Test void testAssignActorsNoActors() {
        Map<Long, Long> res = service.assignActors(Arrays.asList(1L), new ArrayList<>());
        assertNull(res.get(1L));
    }

    @Test void testFormPackageSuccess() {
        List<Take> takes = Arrays.asList(new Take(1, 1, 1, "approved"));
        assertTrue(service.formPackage(takes, new ArrayList<>()).isPresent());
    }

    @Test void testFormPackageBlockedByCriticalDefect() {
        List<Take> takes = Arrays.asList(new Take(1, 1, 1, "approved"));
        List<Defect> defects = Arrays.asList(new Defect(1, 1, 5, 1, 1));
        assertTrue(service.formPackage(takes, defects).isEmpty());
    }

    @Test void testFormPackageNoApprovedTakes() {
        List<Take> takes = Arrays.asList(new Take(1, 1, 1, "rejected"));
        assertTrue(service.formPackage(takes, new ArrayList<>()).isEmpty());
    }

    @Test void testPrioritizeDefectsCalculation() {
        Defect d = new Defect(1, 1, 5, 2, 1);
        service.prioritizeDefects(Arrays.asList(d));
        assertEquals(20, d.getPriority());
    }

    @Test void testPrioritizeDefectsSorting() {
        Defect d1 = new Defect(1, 1, 1, 1, 1);
        Defect d2 = new Defect(2, 1, 5, 5, 5);
        List<Defect> res = service.prioritizeDefects(Arrays.asList(d1, d2));
        assertEquals(2, res.get(0).getId());
    }

    @Test void testProcessTicketSuccess() {
        ticketRepo.save(new Ticket(1, "Client"));
        Optional<Update> up = service.processTicket(1, ticketRepo, updateRepo);
        assertTrue(up.isPresent());
        assertEquals("in_work", ticketRepo.findById(1).get().getStatus());
    }

    @Test void testProcessTicketNotFound() {
        assertTrue(service.processTicket(99, ticketRepo, updateRepo).isEmpty());
    }

    @Test void testParticipantPolymorphism() {
        Participant p = new SoundEngineer(1, "Name");
        assertEquals("Звукорежиссёр", p.getRoleDescription());
    }
    @Test void testEntityType() { assertEquals("Line", new Line(1,1,"").getEntityType()); }
    @Test void testEntityStatus() { Ticket t = new Ticket(1,"C"); t.setStatus("closed"); assertEquals("closed", t.getStatus()); }
    @Test void testRepositorySaveAndFind() { ticketRepo.save(new Ticket(1, "A")); assertTrue(ticketRepo.findById(1).isPresent()); }
    @Test void testRepositoryClear() { ticketRepo.save(new Ticket(1, "A")); ticketRepo.clear(); assertTrue(ticketRepo.findAll().isEmpty()); }
    @Test void testTakeInitialStatus() { assertEquals("approved", new Take(1,1,1,"approved").getStatus()); }
    @Test void testDefectInitialStatus() { assertEquals("open", new Defect(1,1,1,1,1).getStatus()); }
    @Test void testUpdateLinkToTicket() { assertEquals(5L, new Update(1, 5L).getTicketId()); }
    @Test void testLoadIncrement() { Participant p = new QaAudioEngineer(1, "Q"); p.incrementLoad(); assertEquals(1, p.getCurrentLoad()); }
}