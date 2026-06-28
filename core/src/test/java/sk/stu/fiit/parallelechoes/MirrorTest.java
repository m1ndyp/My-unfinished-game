package sk.stu.fiit.parallelechoes;

import org.junit.Before;
import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import static org.junit.Assert.*;

public class MirrorTest {

    @Before
    public void clearEventBus() {
        EventBus.getInstance().clear("level.change");
    }

    @Test
    public void testMirrorActiveByDefault() {
        Mirror mirror = new Mirror(0, 0, 1, true);
        assertTrue(mirror.isActive());
    }

    @Test
    public void testBreakMirror() {
        Mirror mirror = new Mirror(0, 0, 1, true);
        mirror.breakMirror();
        assertFalse(mirror.isActive());
    }

    @Test
    public void testRepairMirror() {
        Mirror mirror = new Mirror(0, 0, 1, true);
        mirror.breakMirror();
        mirror.repair();
        assertTrue(mirror.isActive());
    }

    @Test
    public void testInteractWithMarkWhenActive() {
        Mirror mirror = new Mirror(0, 0, 2, true);
        Mark mark = new Mark(0, 0, true);
        mirror.interact(mark); // не должен крашнуться
        assertTrue(mirror.isActive());
    }

    @Test
    public void testInteractWithAlexDoesNothing() {
        Mirror mirror = new Mirror(0, 0, 2, true);
        Alex alex = new Alex(0, 0, true);
        mirror.interact(alex);
        assertTrue(mirror.isActive());
    }

    @Test
    public void testInteractWhenBroken() {
        Mirror mirror = new Mirror(0, 0, 2, true);
        mirror.breakMirror();
        Mark mark = new Mark(0, 0, true);
        mirror.interact(mark);
        assertFalse(mirror.isActive());
    }

    @Test
    public void testGetXY() {
        Mirror mirror = new Mirror(10, 20, 1, true);
        assertEquals(10f, mirror.getX(), 0.001f);
        assertEquals(20f, mirror.getY(), 0.001f);
    }
}
