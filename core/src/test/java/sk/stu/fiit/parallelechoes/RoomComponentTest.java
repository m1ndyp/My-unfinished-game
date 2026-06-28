package sk.stu.fiit.parallelechoes;

import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import java.util.List;
import static org.junit.Assert.*;

public class RoomComponentTest {

    @Test
    public void testEmptyRoomHasNoWalls() {
        RoomComponent room = new RoomComponent("Test");
        List<Rectangle> walls = room.getWalls(WorldType.REALITY);
        assertTrue(walls.isEmpty());
    }

    @Test
    public void testAddWallComponentAndGetWalls() {
        RoomComponent room = new RoomComponent("Test");
        room.add(new WallComponent(new Rectangle(0, 0, 100, 10), null));
        List<Rectangle> walls = room.getWalls(WorldType.REALITY);
        assertEquals(1, walls.size());
    }

    @Test
    public void testWallWithSpecificWorldTypeFilteredByOther() {
        RoomComponent room = new RoomComponent("Test");
        room.add(new WallComponent(new Rectangle(0, 0, 100, 10), WorldType.REALITY));
        // MIRROR запрашивает — стена только для REALITY, не должна войти
        List<Rectangle> walls = room.getWalls(WorldType.MIRROR);
        assertTrue(walls.isEmpty());
    }

    @Test
    public void testGetSpawnPointReturnsCorrectPoint() {
        RoomComponent room = new RoomComponent("Test");
        room.add(new SpawnComponent(new Vector2(150, 200), WorldType.REALITY));
        Vector2 spawn = room.getSpawnPoint(WorldType.REALITY);
        assertNotNull(spawn);
        assertEquals(150f, spawn.x, 0.001f);
        assertEquals(200f, spawn.y, 0.001f);
    }

    @Test
    public void testGetSpawnPointReturnsNullIfNotFound() {
        RoomComponent room = new RoomComponent("Test");
        room.add(new SpawnComponent(new Vector2(150, 200), WorldType.REALITY));
        Vector2 spawn = room.getSpawnPoint(WorldType.MIRROR);
        assertNull(spawn);
    }

    @Test
    public void testRemoveComponent() {
        RoomComponent room = new RoomComponent("Test");
        WallComponent wall = new WallComponent(new Rectangle(0, 0, 100, 10), null);
        room.add(wall);
        room.remove(wall);
        assertTrue(room.getWalls(WorldType.REALITY).isEmpty());
    }

    @Test
    public void testGetDescriptionContainsName() {
        RoomComponent room = new RoomComponent("MainHall");
        String desc = room.getDescription();
        assertTrue(desc.contains("MainHall"));
    }

    @Test
    public void testNestedRoomsAggregateWalls() {
        RoomComponent parent = new RoomComponent("Parent");
        RoomComponent child = new RoomComponent("Child");
        child.add(new WallComponent(new Rectangle(0, 0, 50, 10), null));
        parent.add(child);
        List<Rectangle> walls = parent.getWalls(WorldType.REALITY);
        assertEquals(1, walls.size());
    }

    @Test
    public void testGetStartingCharactersEmpty() {
        RoomComponent room = new RoomComponent("Test");
        assertTrue(room.getStartingCharacters().isEmpty());
    }

    @Test
    public void testGetShadowsEmpty() {
        RoomComponent room = new RoomComponent("Test");
        assertTrue(room.getShadows().isEmpty());
    }

    @Test
    public void testGetInteractablesEmpty() {
        RoomComponent room = new RoomComponent("Test");
        assertTrue(room.getInteractables().isEmpty());
    }

    @Test
    public void testGetShadowConfigsEmpty() {
        RoomComponent room = new RoomComponent("Test");
        assertTrue(room.getShadowConfigs().isEmpty());
    }
}
