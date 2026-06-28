package sk.stu.fiit.parallelechoes;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import java.util.List;
import static org.junit.Assert.*;

public class CompositeLevelTest {

    // ========== LEVEL 1 ==========

    @Test
    public void testLevel1SpawnPointReality() {
        CompositeLevel level = new CompositeLevel(1, true);
        Vector2 spawn = level.getSpawnPoint(WorldType.REALITY);
        assertNotNull(spawn);
        assertEquals(150f, spawn.x, 0.001f);
        assertEquals(140f, spawn.y, 0.001f);
    }

    @Test
    public void testLevel1SpawnPointMirror() {
        CompositeLevel level = new CompositeLevel(1, true);
        Vector2 spawn = level.getSpawnPoint(WorldType.MIRROR);
        assertNotNull(spawn);
        assertEquals(490f, spawn.x, 0.001f);
    }

    @Test
    public void testLevel1AlexWallsNotEmpty() {
        CompositeLevel level = new CompositeLevel(1, true);
        Rectangle[] walls = level.getAlexWalls();
        assertTrue(walls.length > 0);
    }

    @Test
    public void testLevel1MarkWallsNotEmpty() {
        CompositeLevel level = new CompositeLevel(1, true);
        Rectangle[] walls = level.getMarkWalls();
        assertTrue(walls.length > 0);
    }

    @Test
    public void testLevel1InteractablesContainsDoor() {
        CompositeLevel level = new CompositeLevel(1, true);
        List<Interactable> interactables = level.getInteractables();
        assertFalse(interactables.isEmpty());
        assertTrue(interactables.get(0) instanceof Door);
    }

    @Test
    public void testLevel1ShadowConfigsNotEmpty() {
        CompositeLevel level = new CompositeLevel(1, true);
        List<ShadowConfig> configs = level.getShadowConfigs();
        assertFalse(configs.isEmpty());
    }

    @Test
    public void testLevel1PrintStructureDoesNotCrash() {
        CompositeLevel level = new CompositeLevel(1, true);
        level.printStructure(); // не должен крашнуться
    }

    // ========== LEVEL 2 ==========

    @Test
    public void testLevel2SpawnPointReality() {
        CompositeLevel level = new CompositeLevel(2, true);
        Vector2 spawn = level.getSpawnPoint(WorldType.REALITY);
        assertNotNull(spawn);
        assertEquals(200f, spawn.x, 0.001f);
    }

    @Test
    public void testLevel2SpawnPointMirror() {
        CompositeLevel level = new CompositeLevel(2, true);
        Vector2 spawn = level.getSpawnPoint(WorldType.MIRROR);
        assertNotNull(spawn);
        assertEquals(500f, spawn.x, 0.001f);
    }

    @Test
    public void testLevel2ShadowConfigsNotEmpty() {
        CompositeLevel level = new CompositeLevel(2, true);
        List<ShadowConfig> configs = level.getShadowConfigs();
        assertFalse(configs.isEmpty());
    }

    @Test
    public void testLevel2AlexWallsNotEmpty() {
        CompositeLevel level = new CompositeLevel(2, true);
        assertTrue(level.getAlexWalls().length > 0);
    }
}
