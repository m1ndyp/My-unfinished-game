package sk.stu.fiit.parallelechoes.logic;

import org.junit.Test;
import static org.junit.Assert.*;

public class ShadowTest {

    // ========== 1. CREATION ==========

    @Test
    public void testWeakShadowCreation() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);

        assertEquals("Weak Shadow", shadow.getName());
        assertEquals(5, shadow.getDamage());
        assertEquals(50, shadow.getHealth());
        assertEquals(30f, shadow.getSpeed(), 0.001f);
        assertEquals("Weak", shadow.getType());
        assertTrue(shadow.isAlive());
        assertEquals(mark, shadow.getTarget());
    }

    @Test
    public void testMediumShadowCreation() {
        Mark mark = new Mark(100, 100, true);
        MediumShadow shadow = new MediumShadow(200, 200, mark, true);

        assertEquals("Medium Shadow", shadow.getName());
        assertEquals(10, shadow.getDamage());
        assertEquals(100, shadow.getHealth());
        assertEquals(60f, shadow.getSpeed(), 0.001f);
        assertEquals("MEDIUM", shadow.getType());
    }

    @Test
    public void testStrongShadowCreation() {
        Mark mark = new Mark(100, 100, true);
        StrongShadow shadow = new StrongShadow(200, 200, mark, true);

        assertEquals("Strong Shadow", shadow.getName());
        assertEquals(20, shadow.getDamage());
        assertEquals(200, shadow.getHealth());
        assertEquals(90f, shadow.getSpeed(), 0.001f);
        assertEquals("STRONG", shadow.getType());
    }

    @Test
    public void testAuraShadowCreation() {
        Mark mark = new Mark(100, 100, true);
        AuraShadow shadow = new AuraShadow(200, 200, mark, true);

        assertEquals("Aura Shadow", shadow.getName());
        assertEquals(150, shadow.getHealth());
        assertEquals(10f, shadow.getSpeed(), 0.001f);
        assertEquals("AURA", shadow.getType());
        assertFalse(shadow.getAbilities().isEmpty());
    }

    // ========== 2. ATTACK ==========

    @Test
    public void testWeakShadowAttack() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(90, 100, mark, true);

        shadow.attack();
        assertEquals(95, mark.getStability());
    }

    @Test
    public void testMediumShadowAttack() {
        Mark mark = new Mark(100, 100, true);
        MediumShadow shadow = new MediumShadow(90, 100, mark, true);

        shadow.attack();
        assertEquals(90, mark.getStability());
    }

    @Test
    public void testStrongShadowAttack() {
        Mark mark = new Mark(100, 100, true);
        StrongShadow shadow = new StrongShadow(90, 100, mark, true);

        shadow.attack();
        assertEquals(80, mark.getStability());
    }

    @Test
    public void testAttackWhenMarkIsHidden() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(90, 100, mark, true);

        mark.hide();
        shadow.attack();

        assertEquals(100, mark.getStability());
    }

    @Test
    public void testAttackWhenTooFar() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(500, 500, mark, true);

        shadow.attack();
        assertEquals(100, mark.getStability()); // príliš ďaleko
    }

    @Test
    public void testAttackWithNullTarget() {
        WeakShadow shadow = new WeakShadow(90, 100, null, true);
        shadow.attack(); // nesmie crashnúť
    }

    @Test
    public void testMultipleAttacks() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(90, 100, mark, true);

        shadow.attack();
        shadow.attack();
        shadow.attack();

        assertEquals(85, mark.getStability());
    }

    // ========== 3. HEALTH ==========

    @Test
    public void testTakeDamage() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);

        shadow.takeDamage(20);
        assertEquals(30, shadow.getHealth());
    }

    @Test
    public void testTakeDamageThatKills() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);

        shadow.takeDamage(60);
        assertFalse(shadow.isAlive());
    }

    @Test
    public void testIsAliveReturnsFalseAtZeroHealth() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);

        shadow.takeDamage(50);
        assertFalse(shadow.isAlive());
    }

    // ========== 4. CHASE ==========

    @Test
    public void testChaseMovesTowardsTarget() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);

        float oldX = shadow.getX();
        float oldY = shadow.getY();
        shadow.chase(1.0f);

        assertTrue(shadow.getX() < oldX);
        assertTrue(shadow.getY() < oldY);
    }

    @Test
    public void testChaseWithZeroDelta() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);

        float oldX = shadow.getX();
        float oldY = shadow.getY();
        shadow.chase(0f);

        assertEquals(oldX, shadow.getX(), 0.001f);
        assertEquals(oldY, shadow.getY(), 0.001f);
    }

    @Test
    public void testChaseWithNullTarget() {
        WeakShadow shadow = new WeakShadow(200, 200, null, true);

        float oldX = shadow.getX();
        shadow.chase(1.0f);

        assertEquals(oldX, shadow.getX(), 0.001f);
    }

    @Test
    public void testChaseWhenAtSamePosition() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(100, 100, mark, true);

        shadow.chase(1.0f);

        assertEquals(100f, shadow.getX(), 0.001f);
        assertEquals(100f, shadow.getY(), 0.001f);
    }

    // ========== 5. STRATEGY ==========

    @Test
    public void testNormalChaseStrategyMovesTowardsTarget() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);
        shadow.setChaseStrategy(new NormalChaseStrategy());

        float oldX = shadow.getX();
        shadow.update(1.0f);

        assertTrue(shadow.getX() < oldX);
    }

    @Test
    public void testRetreatStrategyMovesToSpawn() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);
        shadow.setSpawnPoint(300, 300);
        shadow.setChaseStrategy(new RetreatStrategy(300, 300));

        float oldX = shadow.getX();
        shadow.update(1.0f);

        assertTrue(shadow.getX() > oldX);
    }

    @Test
    public void testStrategySwitch() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);

        // NormalChase — ide k Markovi (100)
        shadow.setChaseStrategy(new NormalChaseStrategy());
        shadow.update(1.0f);
        assertTrue(shadow.getX() < 200);

        // RetreatStrategy — ide k spawnu (400)
        shadow.setSpawnPoint(400, 400);
        shadow.setChaseStrategy(new RetreatStrategy(400, 400));
        float xAfterSwitch = shadow.getX();
        shadow.update(1.0f);
        assertTrue(shadow.getX() > xAfterSwitch);
    }

    @Test
    public void testRetreatStrategyStopsAtSpawn() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(205, 205, mark, true);
        shadow.setChaseStrategy(new RetreatStrategy(200, 200));

        for (int i = 0; i < 100; i++) {
            shadow.update(0.016f);
        }

        assertEquals(200f, shadow.getX(), 5f);
        assertEquals(200f, shadow.getY(), 5f);
    }

    // ========== 6. SETTERS ==========

    @Test
    public void testSetTarget() {
        Mark mark1 = new Mark(100, 100, true);
        Mark mark2 = new Mark(200, 200, true);
        WeakShadow shadow = new WeakShadow(90, 100, mark1, true);

        shadow.setTarget(mark2);
        assertEquals(mark2, shadow.getTarget());
    }

    @Test
    public void testSetSpawnPoint() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);

        shadow.setSpawnPoint(300, 400);

        assertEquals(300f, shadow.getSpawnX(), 0.001f);
        assertEquals(400f, shadow.getSpawnY(), 0.001f);
    }

    // ========== 7. UPDATE ==========

    @Test
    public void testUpdateMovesCloser() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);

        float oldX = shadow.getX();
        shadow.update(1.0f);

        assertTrue(shadow.getX() < oldX);
    }

    @Test
    public void testUpdateDoesNotAttackHiddenMark() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(90, 100, mark, true);

        mark.hide();
        for (int i = 0; i < 500; i++) {
            shadow.update(0.016f);
        }

        assertEquals(100, mark.getStability());
    }

    @Test
    public void testUpdateWithZeroDelta() {
        Mark mark = new Mark(100, 100, true);
        WeakShadow shadow = new WeakShadow(200, 200, mark, true);

        float oldX = shadow.getX();
        shadow.update(0f);

        assertEquals(oldX, shadow.getX(), 0.001f);
    }

    // ========== 8. AURA SHADOW ==========

    @Test
    public void testAuraShadowHasDecorator() {
        Mark mark = new Mark(100, 100, true);
        AuraShadow shadow = new AuraShadow(200, 200, mark, true);

        assertEquals(1, shadow.getAbilities().size());
        assertTrue(shadow.getAbilities().get(0) instanceof FearAuraDecorator);
    }

    @Test
    public void testAuraShadowUpdateMovesCloser() {
        Mark mark = new Mark(100, 100, true);
        AuraShadow shadow = new AuraShadow(200, 200, mark, true);

        float oldX = shadow.getX();
        shadow.update(1.0f);

        assertTrue(shadow.getX() < oldX);
    }
}
