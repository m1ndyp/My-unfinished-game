package sk.stu.fiit.parallelechoes;

import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import static org.junit.Assert.*;

public class ShadowConfigTest {

    @Test
    public void testGetClassName() {
        ShadowConfig config = new ShadowConfig("WeakShadow", 100, 200);
        assertEquals("WeakShadow", config.getClassName());
    }

    @Test
    public void testGetX() {
        ShadowConfig config = new ShadowConfig("WeakShadow", 100, 200);
        assertEquals(100f, config.getX(), 0.001f);
    }

    @Test
    public void testGetY() {
        ShadowConfig config = new ShadowConfig("WeakShadow", 100, 200);
        assertEquals(200f, config.getY(), 0.001f);
    }
}
