package sk.stu.fiit.parallelechoes;

import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import static org.junit.Assert.*;

public class ShadowComponentTest {

    @Test
    public void testGetShadowConfigsReturnsSingle() {
        ShadowConfig config = new ShadowConfig("WeakShadow", 100, 200);
        ShadowComponent comp = new ShadowComponent(config);
        assertEquals(1, comp.getShadowConfigs().size());
        assertEquals("WeakShadow", comp.getShadowConfigs().get(0).getClassName());
    }

    @Test
    public void testGetWallsEmpty() {
        ShadowComponent comp = new ShadowComponent(new ShadowConfig("WeakShadow", 0, 0));
        assertTrue(comp.getWalls(WorldType.REALITY).isEmpty());
    }

    @Test
    public void testGetSpawnPointNull() {
        ShadowComponent comp = new ShadowComponent(new ShadowConfig("WeakShadow", 0, 0));
        assertNull(comp.getSpawnPoint(WorldType.REALITY));
    }

    @Test
    public void testGetStartingCharactersEmpty() {
        ShadowComponent comp = new ShadowComponent(new ShadowConfig("WeakShadow", 0, 0));
        assertTrue(comp.getStartingCharacters().isEmpty());
    }

    @Test
    public void testGetShadowsEmpty() {
        ShadowComponent comp = new ShadowComponent(new ShadowConfig("WeakShadow", 0, 0));
        assertTrue(comp.getShadows().isEmpty());
    }

    @Test
    public void testGetInteractablesEmpty() {
        ShadowComponent comp = new ShadowComponent(new ShadowConfig("WeakShadow", 0, 0));
        assertTrue(comp.getInteractables().isEmpty());
    }

    @Test
    public void testGetDescriptionNotNull() {
        ShadowComponent comp = new ShadowComponent(new ShadowConfig("WeakShadow", 0, 0));
        assertNotNull(comp.getDescription());
    }
}
