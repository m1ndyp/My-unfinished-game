package sk.stu.fiit.parallelechoes;

import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import static org.junit.Assert.*;

public class ShadowAbilityDecoratorTest {

    @Test
    public void testGetNameDelegatesToWrapped() {
        WeakShadow shadow = new WeakShadow(0, 0, null, true);
        BasicAttack basic = new BasicAttack(shadow);
        FearAuraDecorator decorator = new FearAuraDecorator(basic, shadow, 100f, 5);
        assertEquals("Basic Attack", decorator.getName());
    }

    @Test
    public void testGetDescriptionContainsFearAura() {
        WeakShadow shadow = new WeakShadow(0, 0, null, true);
        BasicAttack basic = new BasicAttack(shadow);
        FearAuraDecorator decorator = new FearAuraDecorator(basic, shadow, 100f, 5);
        assertTrue(decorator.getDescription().contains("Fear aura"));
    }

    @Test
    public void testGetManaCostIsZero() {
        WeakShadow shadow = new WeakShadow(0, 0, null, true);
        BasicAttack basic = new BasicAttack(shadow);
        FearAuraDecorator decorator = new FearAuraDecorator(basic, shadow, 100f, 5);
        assertEquals(0, decorator.getManaCost());
    }

    @Test
    public void testExecuteWithTargetOutsideRadius() {
        Mark mark = new Mark(1000, 1000, true);
        WeakShadow shadow = new WeakShadow(0, 0, mark, true);
        BasicAttack basic = new BasicAttack(shadow);
        FearAuraDecorator decorator = new FearAuraDecorator(basic, shadow, 10f, 5);
        decorator.execute(mark); // не должен крашнуться
        assertEquals(100, mark.getStability()); // слишком далеко для ауры И атаки
    }

    @Test
    public void testExecuteWithTargetInsideRadius() {
        Mark mark = new Mark(5, 0, true);
        WeakShadow shadow = new WeakShadow(0, 0, mark, true);
        BasicAttack basic = new BasicAttack(shadow);
        FearAuraDecorator decorator = new FearAuraDecorator(basic, shadow, 100f, 5);
        // много итераций — BasicAttack точно сработает (distance < 50)
        for (int i = 0; i < 10; i++) {
            decorator.execute(mark);
        }
        assertTrue(mark.getStability() < 100);
    }
}
