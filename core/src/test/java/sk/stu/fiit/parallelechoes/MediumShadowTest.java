package sk.stu.fiit.parallelechoes;

import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import static org.junit.Assert.*;

public class MediumShadowTest {

    @Test
    public void testUpdateMovesCloser() {
        Mark mark = new Mark(100, 100, true);
        MediumShadow shadow = new MediumShadow(200, 200, mark, true);
        float oldX = shadow.getX();
        shadow.update(1.0f);
        assertTrue(shadow.getX() < oldX);
    }

    @Test
    public void testUpdateWithZeroDelta() {
        Mark mark = new Mark(100, 100, true);
        MediumShadow shadow = new MediumShadow(200, 200, mark, true);
        float oldX = shadow.getX();
        shadow.update(0f);
        assertEquals(oldX, shadow.getX(), 0.001f);
    }

    @Test
    public void testTakeDamageReducesHealth() {
        Mark mark = new Mark(100, 100, true);
        MediumShadow shadow = new MediumShadow(200, 200, mark, true);
        shadow.takeDamage(50);
        assertEquals(50, shadow.getHealth());
    }

    @Test
    public void testTakeDamageThatKills() {
        Mark mark = new Mark(100, 100, true);
        MediumShadow shadow = new MediumShadow(200, 200, mark, true);
        shadow.takeDamage(100);
        assertFalse(shadow.isAlive());
    }
}
