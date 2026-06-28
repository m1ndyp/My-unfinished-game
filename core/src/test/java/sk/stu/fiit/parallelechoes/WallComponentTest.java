package sk.stu.fiit.parallelechoes;

import com.badlogic.gdx.math.Rectangle;
import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import java.util.List;
import static org.junit.Assert.*;

public class WallComponentTest {

    @Test
    public void testNullWorldReturnsWallForAnyType() {
        WallComponent wall = new WallComponent(new Rectangle(0, 0, 100, 10), null);
        assertEquals(1, wall.getWalls(WorldType.REALITY).size());
        assertEquals(1, wall.getWalls(WorldType.MIRROR).size());
    }

    @Test
    public void testRealityWallNotReturnedForMirror() {
        WallComponent wall = new WallComponent(new Rectangle(0, 0, 100, 10), WorldType.REALITY);
        assertTrue(wall.getWalls(WorldType.MIRROR).isEmpty());
    }

    @Test
    public void testRealityWallReturnedForReality() {
        WallComponent wall = new WallComponent(new Rectangle(0, 0, 100, 10), WorldType.REALITY);
        assertEquals(1, wall.getWalls(WorldType.REALITY).size());
    }

    @Test
    public void testGetSpawnPointReturnsNull() {
        WallComponent wall = new WallComponent(new Rectangle(0, 0, 100, 10), null);
        assertNull(wall.getSpawnPoint(WorldType.REALITY));
    }

    @Test
    public void testGetStartingCharactersEmpty() {
        WallComponent wall = new WallComponent(new Rectangle(0, 0, 100, 10), null);
        assertTrue(wall.getStartingCharacters().isEmpty());
    }

    @Test
    public void testGetShadowsEmpty() {
        WallComponent wall = new WallComponent(new Rectangle(0, 0, 100, 10), null);
        assertTrue(wall.getShadows().isEmpty());
    }

    @Test
    public void testGetInteractablesEmpty() {
        WallComponent wall = new WallComponent(new Rectangle(0, 0, 100, 10), null);
        assertTrue(wall.getInteractables().isEmpty());
    }

    @Test
    public void testGetDescriptionNotNull() {
        WallComponent wall = new WallComponent(new Rectangle(0, 0, 100, 10), null);
        assertNotNull(wall.getDescription());
    }

    @Test
    public void testGetShadowConfigsEmpty() {
        WallComponent wall = new WallComponent(new Rectangle(0, 0, 100, 10), null);
        assertTrue(wall.getShadowConfigs().isEmpty());
    }
}
