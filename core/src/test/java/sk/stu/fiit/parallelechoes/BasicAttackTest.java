package sk.stu.fiit.parallelechoes;

import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import static org.junit.Assert.*;

public class BasicAttackTest {

    @Test
    public void testExecuteAttacksTarget() {
        Mark mark = new Mark(90, 100, true);
        WeakShadow shadow = new WeakShadow(90, 100, mark, true);
        BasicAttack attack = new BasicAttack(shadow);
        attack.execute(mark);
        assertEquals(95, mark.getStability());
    }

    @Test
    public void testGetName() {
        WeakShadow shadow = new WeakShadow(0, 0, null, true);
        BasicAttack attack = new BasicAttack(shadow);
        assertEquals("Basic Attack", attack.getName());
    }

    @Test
    public void testGetDescription() {
        WeakShadow shadow = new WeakShadow(0, 0, null, true);
        BasicAttack attack = new BasicAttack(shadow);
        assertNotNull(attack.getDescription());
        assertTrue(attack.getDescription().contains("5"));
    }

    @Test
    public void testGetManaCostIsZero() {
        WeakShadow shadow = new WeakShadow(0, 0, null, true);
        BasicAttack attack = new BasicAttack(shadow);
        assertEquals(0, attack.getManaCost());
    }

    @Test
    public void testExecuteOnHiddenMarkDoesNothing() {
        Mark mark = new Mark(90, 100, true);
        WeakShadow shadow = new WeakShadow(90, 100, mark, true);
        BasicAttack attack = new BasicAttack(shadow);
        mark.hide();
        attack.execute(mark);
        assertEquals(100, mark.getStability());
    }
}
