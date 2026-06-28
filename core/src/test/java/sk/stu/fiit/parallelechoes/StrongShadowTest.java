package sk.stu.fiit.parallelechoes;

import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import static org.junit.Assert.*;

public class StrongShadowTest {

    @Test
    public void testUpdateMovesCloser() {
        Mark mark = new Mark(100, 100, true);
        StrongShadow shadow = new StrongShadow(200, 200, mark, true);
        float oldX = shadow.getX();
        shadow.update(1.0f);
        assertTrue(shadow.getX() < oldX);
    }

    @Test
    public void testUpdateWithZeroDelta() {
        Mark mark = new Mark(100, 100, true);
        StrongShadow shadow = new StrongShadow(200, 200, mark, true);
        float oldX = shadow.getX();
        shadow.update(0f);
        assertEquals(oldX, shadow.getX(), 0.001f);
    }

    @Test
    public void testTakeDamageReducesHealth() {
        Mark mark = new Mark(100, 100, true);
        StrongShadow shadow = new StrongShadow(200, 200, mark, true);
        shadow.takeDamage(100);
        assertEquals(100, shadow.getHealth());
    }

    @Test
    public void testTakeDamageThatKills() {
        Mark mark = new Mark(100, 100, true);
        StrongShadow shadow = new StrongShadow(200, 200, mark, true);
        shadow.takeDamage(200);
        assertFalse(shadow.isAlive());
    }
}
