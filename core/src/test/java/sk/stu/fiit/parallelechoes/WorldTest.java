package sk.stu.fiit.parallelechoes;

import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import static org.junit.Assert.*;

public class WorldTest {

    @Test
    public void testGetTypeReturnsCorrectType() {
        CompositeLevel level = new CompositeLevel(1, true);
        RealityWorld world = new RealityWorld(level);
        assertEquals(WorldType.REALITY, world.getType());
    }

    @Test
    public void testAddAndGetCharacters() {
        CompositeLevel level = new CompositeLevel(1, true);
        RealityWorld world = new RealityWorld(level);
        Alex alex = new Alex(100, 100, true);
        world.addCharacter(alex);
        assertEquals(1, world.getCharacters().size());
        assertSame(alex, world.getCharacters().get(0));
    }

    @Test
    public void testGetCharactersEmptyByDefault() {
        CompositeLevel level = new CompositeLevel(1, true);
        RealityWorld world = new RealityWorld(level);
        assertTrue(world.getCharacters().isEmpty());
    }

    @Test
    public void testUpdateDoesNotCrash() {
        CompositeLevel level = new CompositeLevel(1, true);
        RealityWorld world = new RealityWorld(level);
        world.update(0.016f); // не должен крашнуться
    }

    @Test
    public void testGetDescriptionRealityWorld() {
        CompositeLevel level = new CompositeLevel(1, true);
        RealityWorld world = new RealityWorld(level);
        assertNotNull(world.getDescription());
        assertTrue(world.getDescription().toLowerCase().contains("reality"));
    }

    @Test
    public void testAddMultipleCharacters() {
        CompositeLevel level = new CompositeLevel(1, true);
        RealityWorld world = new RealityWorld(level);
        world.addCharacter(new Alex(0, 0, true));
        world.addCharacter(new Mark(0, 0, true));
        assertEquals(2, world.getCharacters().size());
    }
}
