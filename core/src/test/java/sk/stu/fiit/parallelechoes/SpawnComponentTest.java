package sk.stu.fiit.parallelechoes;

import com.badlogic.gdx.math.Vector2;
import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import static org.junit.Assert.*;

public class SpawnComponentTest {

    @Test
    public void testGetSpawnPointCorrectWorldType() {
        SpawnComponent spawn = new SpawnComponent(new Vector2(100, 200), WorldType.REALITY);
        Vector2 point = spawn.getSpawnPoint(WorldType.REALITY);
        assertNotNull(point);
        assertEquals(100f, point.x, 0.001f);
        assertEquals(200f, point.y, 0.001f);
    }

    @Test
    public void testGetSpawnPointWrongWorldTypeReturnsNull() {
        SpawnComponent spawn = new SpawnComponent(new Vector2(100, 200), WorldType.REALITY);
        assertNull(spawn.getSpawnPoint(WorldType.MIRROR));
    }

    @Test
    public void testGetWallsEmpty() {
        SpawnComponent spawn = new SpawnComponent(new Vector2(0, 0), WorldType.REALITY);
        assertTrue(spawn.getWalls(WorldType.REALITY).isEmpty());
    }

    @Test
    public void testGetStartingCharactersEmpty() {
        SpawnComponent spawn = new SpawnComponent(new Vector2(0, 0), WorldType.REALITY);
        assertTrue(spawn.getStartingCharacters().isEmpty());
    }

    @Test
    public void testGetShadowsEmpty() {
        SpawnComponent spawn = new SpawnComponent(new Vector2(0, 0), WorldType.REALITY);
        assertTrue(spawn.getShadows().isEmpty());
    }

    @Test
    public void testGetInteractablesEmpty() {
        SpawnComponent spawn = new SpawnComponent(new Vector2(0, 0), WorldType.REALITY);
        assertTrue(spawn.getInteractables().isEmpty());
    }

    @Test
    public void testGetDescriptionContainsWorldType() {
        SpawnComponent spawn = new SpawnComponent(new Vector2(0, 0), WorldType.MIRROR);
        assertTrue(spawn.getDescription().contains("MIRROR"));
    }

    @Test
    public void testGetShadowConfigsEmpty() {
        SpawnComponent spawn = new SpawnComponent(new Vector2(0, 0), WorldType.REALITY);
        assertTrue(spawn.getShadowConfigs().isEmpty());
    }
}
