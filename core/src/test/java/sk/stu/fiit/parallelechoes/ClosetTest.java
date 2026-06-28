package sk.stu.fiit.parallelechoes;

import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.*;

public class ClosetTest {

    // ========== 1. CREATION ==========

    @Test
    public void testClosetCreation() {
        Closet closet = new Closet(100, 150, true);
        assertFalse(closet.isOccupied());
    }

    // ========== 2. ENTER/EXIT ==========

    @Test
    public void testEnterCloset() {
        Closet closet = new Closet(100, 100, true);
        Mark mark = new Mark(100, 100, true);

        closet.enter(mark);

        assertTrue(closet.isOccupied());
        assertTrue(mark.isHidden());
    }

    @Test
    public void testExitCloset() {
        Closet closet = new Closet(100, 100, true);
        Mark mark = new Mark(100, 100, true);

        closet.enter(mark);
        closet.exit(mark);

        assertFalse(closet.isOccupied());
        assertFalse(mark.isHidden());
    }

    @Test(expected = ClosetOccupiedException.class)
    public void testEnterOccupiedClosetThrowsException() {
        Closet closet = new Closet(100, 100, true);
        Mark mark1 = new Mark(100, 100, true);
        Mark mark2 = new Mark(100, 100, true);

        closet.enter(mark1);
        closet.enter(mark2); // musí hodiť výnimku
    }

    @Test
    public void testExitOnlyByOccupant() {
        Closet closet = new Closet(100, 100, true);
        Mark mark1 = new Mark(100, 100, true);
        Mark mark2 = new Mark(100, 100, true);

        closet.enter(mark1);
        closet.exit(mark2); // iný mark — nič sa nestane

        assertTrue(closet.isOccupied());
        assertTrue(mark1.isHidden());
    }

    // ========== 3. INTERACT ==========

    @Test
    public void testInteractEntersAndExits() {
        Closet closet = new Closet(100, 100, true);
        Mark mark = new Mark(100, 100, true);

        closet.interact(mark);
        assertTrue(closet.isOccupied());

        closet.interact(mark);
        assertFalse(closet.isOccupied());
    }

    @Test
    public void testAlexCannotUseCloset() {
        Closet closet = new Closet(100, 100, true);
        Alex alex = new Alex(100, 100, true);

        closet.interact(alex);
        assertFalse(closet.isOccupied());
    }

    // ========== 4. STRATEGY SWITCHING ==========

    @Test
    public void testEnterSwitchesStrategyToRetreat() {
        Closet closet = new Closet(100, 100, true);
        Mark mark = new Mark(500, 500, true);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);
        shadow.setSpawnPoint(200, 200);

        List<Shadow> shadows = new ArrayList<>();
        shadows.add(shadow);
        closet.setShadows(shadows);

        closet.enter(mark);

        float oldX = shadow.getX();
        shadow.update(1.0f);
        assertTrue(shadow.getX() <= oldX);
    }

    @Test
    public void testExitRestoresChaseStrategy() {
        Closet closet = new Closet(100, 100, true);
        Mark mark = new Mark(500, 500, true);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);
        shadow.setSpawnPoint(200, 200);

        List<Shadow> shadows = new ArrayList<>();
        shadows.add(shadow);
        closet.setShadows(shadows);

        closet.enter(mark);
        closet.exit(mark);

        float oldX = shadow.getX();
        shadow.update(1.0f);
        assertTrue(shadow.getX() > oldX);
    }
}
