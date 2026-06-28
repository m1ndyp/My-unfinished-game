package sk.stu.fiit.parallelechoes;

import com.badlogic.gdx.math.Rectangle;
import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.Alex;

import static org.junit.Assert.*;

public class CharacterTest {

    // ========== 1. CREATION ==========

    @Test
    public void testCreationSetsPosition() {
        Alex alex = new Alex(100, 200, true);
        assertEquals(100f, alex.getX(), 0.001f);
        assertEquals(200f, alex.getY(), 0.001f);
    }

    @Test
    public void testCreationDefaultState() {
        Alex alex = new Alex(0, 0, true);
        assertTrue(alex.isActive());
        assertTrue(alex.isAlive());
    }

    // ========== 2. SET POSITION ==========

    @Test
    public void testSetPosition() {
        Alex alex = new Alex(0, 0, true);
        alex.setPosition(300, 400);
        assertEquals(300f, alex.getX(), 0.001f);
        assertEquals(400f, alex.getY(), 0.001f);
    }

    @Test
    public void testSetPositionNegative() {
        Alex alex = new Alex(0, 0, true);
        alex.setPosition(-50, -100);
        assertEquals(-50f, alex.getX(), 0.001f);
        assertEquals(-100f, alex.getY(), 0.001f);
    }

    @Test
    public void testSetPositionMultipleTimes() {
        Alex alex = new Alex(0, 0, true);
        alex.setPosition(100, 200);
        alex.setPosition(300, 400);
        assertEquals(300f, alex.getX(), 0.001f);
        assertEquals(400f, alex.getY(), 0.001f);
    }

    // ========== 3. ACTIVE ==========

    @Test
    public void testSetActiveFalse() {
        Alex alex = new Alex(0, 0, true);
        alex.setActive(false);
        assertFalse(alex.isActive());
    }

    @Test
    public void testSetActiveTrue() {
        Alex alex = new Alex(0, 0, true);
        alex.setActive(false);
        alex.setActive(true);
        assertTrue(alex.isActive());
    }

    // ========== 4. CHECK COLLISION ==========

    @Test
    public void testCheckCollisionNoWalls() {
        Alex alex = new Alex(100, 100, true);
        Rectangle[] walls = new Rectangle[0];
        assertTrue(alex.checkCollision(200, 200, walls));
    }

    @Test
    public void testCheckCollisionOverlapsWall() {
        Alex alex = new Alex(100, 100, true);
        Rectangle[] walls = new Rectangle[]{
            new Rectangle(150, 150, 100, 100)
        };
        assertFalse(alex.checkCollision(160, 160, walls));
    }

    @Test
    public void testCheckCollisionNotOverlapping() {
        Alex alex = new Alex(100, 100, true);
        Rectangle[] walls = new Rectangle[]{
            new Rectangle(500, 500, 100, 100)
        };
        assertTrue(alex.checkCollision(100, 100, walls));
    }

    @Test
    public void testCheckCollisionMultipleWallsOneOverlaps() {
        Alex alex = new Alex(100, 100, true);
        Rectangle[] walls = new Rectangle[]{
            new Rectangle(500, 500, 50, 50),
            new Rectangle(600, 600, 50, 50),
            new Rectangle(100, 100, 50, 50)
        };
        assertFalse(alex.checkCollision(100, 100, walls));
    }

    @Test
    public void testCheckCollisionMultipleWallsNoneOverlap() {
        Alex alex = new Alex(100, 100, true);
        Rectangle[] walls = new Rectangle[]{
            new Rectangle(500, 500, 50, 50),
            new Rectangle(600, 600, 50, 50)
        };
        assertTrue(alex.checkCollision(100, 100, walls));
    }

    @Test
    public void testCheckCollisionBorderTouch() {
        Alex alex = new Alex(100, 100, true);
        Rectangle[] walls = new Rectangle[]{
            new Rectangle(132, 100, 50, 50)
        };
        assertTrue(alex.checkCollision(100, 100, walls));
    }

    // ========== 5. IS ALIVE ==========

    @Test
    public void testIsAliveDefaultTrue() {
        Alex alex = new Alex(0, 0, true);
        assertTrue(alex.isAlive());
    }
}
