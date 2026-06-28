package sk.stu.fiit.parallelechoes;

import org.junit.Before;
import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import static org.junit.Assert.*;

public class MirrorWorldTest {

    @Before
    public void clearEventBus() {
        EventBus.getInstance().clear("light.changed");
    }

    @Test
    public void testGetTypeIsMirror() {
        CompositeLevel level = new CompositeLevel(1, true);
        Mark mark = new Mark(0, 0, true);
        MirrorWorld world = new MirrorWorld(level, mark);
        assertEquals(WorldType.MIRROR, world.getType());
    }

    @Test
    public void testGetDescriptionContainsMirror() {
        CompositeLevel level = new CompositeLevel(1, true);
        Mark mark = new Mark(0, 0, true);
        MirrorWorld world = new MirrorWorld(level, mark);
        assertTrue(world.getDescription().toLowerCase().contains("mirror"));
    }

    @Test
    public void testAddShadowAndGet() {
        CompositeLevel level = new CompositeLevel(1, true);
        Mark mark = new Mark(0, 0, true);
        MirrorWorld world = new MirrorWorld(level, mark);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);
        world.addShadow(shadow);
        assertEquals(1, world.getShadows().size());
    }

    @Test
    public void testGetShadowsEmptyByDefault() {
        CompositeLevel level = new CompositeLevel(1, true);
        Mark mark = new Mark(0, 0, true);
        MirrorWorld world = new MirrorWorld(level, mark);
        assertTrue(world.getShadows().isEmpty());
    }

    @Test
    public void testUpdateMovesAliveShadows() {
        CompositeLevel level = new CompositeLevel(1, true);
        Mark mark = new Mark(100, 100, true);
        MirrorWorld world = new MirrorWorld(level, mark);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);
        world.addShadow(shadow);

        float oldX = shadow.getX();
        world.update(1.0f);
        assertTrue(shadow.getX() < oldX);
    }

    @Test
    public void testUpdateSkipsDeadShadows() {
        CompositeLevel level = new CompositeLevel(1, true);
        Mark mark = new Mark(100, 100, true);
        MirrorWorld world = new MirrorWorld(level, mark);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);
        shadow.takeDamage(100); // убиваем
        world.addShadow(shadow);

        float oldX = shadow.getX();
        world.update(1.0f);
        assertEquals(oldX, shadow.getX(), 0.001f); // не двигается
    }

    @Test
    public void testLightOnEventMakesShadowsRetreat() {
        CompositeLevel level = new CompositeLevel(1, true);
        Mark mark = new Mark(100, 100, true);
        MirrorWorld world = new MirrorWorld(level, mark);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);
        world.addShadow(shadow);

        EventBus.getInstance().publish(new Event<>("light.changed", true));
        assertTrue(shadow.isRetreating());
    }

    @Test
    public void testLightOffEventRestoresShadows() {
        CompositeLevel level = new CompositeLevel(1, true);
        Mark mark = new Mark(100, 100, true);
        MirrorWorld world = new MirrorWorld(level, mark);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);
        world.addShadow(shadow);

        EventBus.getInstance().publish(new Event<>("light.changed", true));
        EventBus.getInstance().publish(new Event<>("light.changed", false));
        assertFalse(shadow.isRetreating());
    }

    @Test
    public void testAddCharacterAndGet() {
        CompositeLevel level = new CompositeLevel(1, true);
        Mark mark = new Mark(0, 0, true);
        MirrorWorld world = new MirrorWorld(level, mark);
        world.addCharacter(mark);
        assertEquals(1, world.getCharacters().size());
    }
}
