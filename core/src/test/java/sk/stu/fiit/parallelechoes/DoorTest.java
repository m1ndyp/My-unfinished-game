package sk.stu.fiit.parallelechoes;

import org.junit.Before;
import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import static org.junit.Assert.*;

public class DoorTest {

    @Before
    public void clearEventBus() {
        EventBus.getInstance().clear("level.change");
    }

    // ========== 1. CREATION ==========

    @Test
    public void testDoorCreationDefaults() {
        Door door = new Door(50, 100, 2, true);
        assertFalse(door.isLocked());
        assertFalse(door.isOpen());
    }

    // ========== 2. OPEN / CLOSE ==========

    @Test
    public void testOpenUnlockedDoor() {
        Door door = new Door(0, 0, 1, true);
        door.open();
        assertTrue(door.isOpen());
    }

    @Test
    public void testOpenLockedDoorDoesNotOpen() {
        Door door = new Door(0, 0, 1, true);
        door.lock();
        door.open();
        assertFalse(door.isOpen());
    }

    @Test
    public void testCloseDoor() {
        Door door = new Door(0, 0, 1, true);
        door.open();
        door.close();
        assertFalse(door.isOpen());
    }

    // ========== 3. LOCK / UNLOCK ==========

    @Test
    public void testLockDoor() {
        Door door = new Door(0, 0, 1, true);
        door.lock();
        assertTrue(door.isLocked());
    }

    @Test
    public void testUnlockDoor() {
        Door door = new Door(0, 0, 1, true);
        door.lock();
        door.unlock();
        assertFalse(door.isLocked());
    }

    @Test
    public void testUnlockAllowsOpen() {
        Door door = new Door(0, 0, 1, true);
        door.lock();
        door.unlock();
        door.open();
        assertTrue(door.isOpen());
    }

    // ========== 4. INTERACT ==========

    @Test
    public void testInteractOpensClosedDoor() {
        Door door = new Door(0, 0, 1, true);
        Alex alex = new Alex(0, 0, true);
        door.interact(alex);
        assertTrue(door.isOpen());
    }

    @Test
    public void testInteractClosesOpenDoor() {
        Door door = new Door(0, 0, 1,true);
        Alex alex = new Alex(0, 0, true);
        door.interact(alex);
        door.interact(alex);
        assertFalse(door.isOpen());
    }

    @Test
    public void testInteractLockedDoorStaysClosed() {
        Door door = new Door(0, 0, 1,true);
        door.lock();
        Alex alex = new Alex(0, 0, true);
        door.interact(alex);
        assertFalse(door.isOpen());
    }

    // ========== 5. GETTERS ==========

    @Test
    public void testGetXY() {
        Door door = new Door(123, 456, 3, true);
        assertEquals(123f, door.getX(), 0.001f);
        assertEquals(456f, door.getY(), 0.001f);
    }
}
