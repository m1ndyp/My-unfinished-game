package sk.stu.fiit.parallelechoes;

import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import static org.junit.Assert.*;

public class InteractableComponentTest {

    @Test
    public void testGetInteractablesReturnsDoor() {
        Door door = new Door(0, 0, 1, true);
        InteractableComponent comp = new InteractableComponent(door);
        assertEquals(1, comp.getInteractables().size());
        assertSame(door, comp.getInteractables().get(0));
    }

    @Test
    public void testGetWallsEmpty() {
        InteractableComponent comp = new InteractableComponent(new Door(0, 0, 1, true));
        assertTrue(comp.getWalls(WorldType.REALITY).isEmpty());
    }

    @Test
    public void testGetSpawnPointNull() {
        InteractableComponent comp = new InteractableComponent(new Door(0, 0, 1, true));
        assertNull(comp.getSpawnPoint(WorldType.REALITY));
    }

    @Test
    public void testGetStartingCharactersEmpty() {
        InteractableComponent comp = new InteractableComponent(new Door(0, 0, 1, true));
        assertTrue(comp.getStartingCharacters().isEmpty());
    }

    @Test
    public void testGetShadowsEmpty() {
        InteractableComponent comp = new InteractableComponent(new Door(0, 0, 1, true));
        assertTrue(comp.getShadows().isEmpty());
    }

    @Test
    public void testGetDescriptionIsDoor() {
        InteractableComponent comp = new InteractableComponent(new Door(0, 0, 1, true));
        assertEquals("Door", comp.getDescription());
    }

    @Test
    public void testGetShadowConfigsEmpty() {
        InteractableComponent comp = new InteractableComponent(new Door(0, 0, 1, true));
        assertTrue(comp.getShadowConfigs().isEmpty());
    }
}
