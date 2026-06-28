package sk.stu.fiit.parallelechoes;

import com.badlogic.gdx.math.Rectangle;
import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.Alex;

import static org.junit.Assert.*;

public class AlexTest {

    // ========== 1. CREATION ==========

    @Test
    public void testAlexCreationWithTestMode() {
        Alex alex = new Alex(100, 200, true);
        assertEquals(100, alex.getX(), 0.001f);
        assertEquals(200, alex.getY(), 0.001f);
        assertTrue(alex.isActive());
        assertTrue(alex.isAlive());
    }

    // ========== 2. SET POSITION ==========

    @Test
    public void testSetPosition() {
        Alex alex = new Alex(0, 0, true);
        alex.setPosition(300, 400);
        assertEquals(300, alex.getX(), 0.001f);
        assertEquals(400, alex.getY(), 0.001f);
    }

    @Test
    public void testSetPositionMultipleTimes() {
        Alex alex = new Alex(50, 60, true);
        alex.setPosition(10, 20);
        assertEquals(10, alex.getX(), 0.001f);
        assertEquals(20, alex.getY(), 0.001f);

        alex.setPosition(-5, -5);
        assertEquals(-5, alex.getX(), 0.001f);
        assertEquals(-5, alex.getY(), 0.001f);
    }

    // ========== 3. INHERITED PROPERTIES ==========

    @Test
    public void testActiveAndAliveDefaultTrue() {
        Alex alex = new Alex(0, 0, true);
        assertTrue(alex.isActive());
        assertTrue(alex.isAlive());
    }

    @Test
    public void testSetActive() {
        Alex alex = new Alex(0, 0, true);
        alex.setActive(false);
        assertFalse(alex.isActive());
        alex.setActive(true);
        assertTrue(alex.isActive());
    }

    // ========== 4. COLLISION ==========

    @Test
    public void testCheckCollisionNoWalls() {
        Alex alex = new Alex(100, 100, true);
        Rectangle[] walls = new Rectangle[0];
        assertTrue(alex.checkCollision(200, 200, walls));
    }

    @Test
    public void testCheckCollisionWithWall() {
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
    public void testCheckCollisionMultipleWalls() {
        Alex alex = new Alex(100, 100, true);
        Rectangle[] walls = new Rectangle[]{
            new Rectangle(0, 0, 50, 50),
            new Rectangle(200, 200, 50, 50),
            new Rectangle(100, 100, 50, 50)
        };
        assertFalse(alex.checkCollision(100, 100, walls));
    }
}
