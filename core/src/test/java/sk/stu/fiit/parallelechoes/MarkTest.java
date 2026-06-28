package sk.stu.fiit.parallelechoes;

import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import static org.junit.Assert.*;

public class MarkTest {

    // ========== 1. CREATION ==========

    @Test
    public void testMarkCreationDefaults() {
        Mark mark = new Mark(100, 200, true);
        assertEquals(100, mark.getStability());
        assertFalse(mark.isHidden());
        assertEquals(100f, mark.getX(), 0.001f);
        assertEquals(200f, mark.getY(), 0.001f);
    }

    // ========== 2. TAKE FEAR ==========

    @Test
    public void testTakeFearReducesStability() {
        Mark mark = new Mark(0, 0, true);
        mark.takeFear(30);
        assertEquals(70, mark.getStability());
    }

    @Test
    public void testTakeFearDoesNotGoBelowZero() {
        Mark mark = new Mark(0, 0, true);
        try {
            mark.takeFear(200);
        } catch (StabilityZeroException e) {
            // expected
        }
        assertEquals(0, mark.getStability());
    }

    @Test
    public void testTakeFearZeroAmountDoesNothing() {
        Mark mark = new Mark(0, 0, true);
        mark.takeFear(0);
        assertEquals(100, mark.getStability());
    }

    @Test(expected = StabilityZeroException.class)
    public void testTakeFearThrowsWhenStabilityReachesZero() {
        Mark mark = new Mark(0, 0, true);
        mark.takeFear(100);
    }

    @Test
    public void testTakeFearNegativeAmountDoesNothing() {
        Mark mark = new Mark(0, 0, true);
        mark.takeFear(-10);
        assertEquals(100, mark.getStability());
    }

    // ========== 3. HIDE / REVEAL ==========

    @Test
    public void testHideMark() {
        Mark mark = new Mark(0, 0, true);
        mark.hide();
        assertTrue(mark.isHidden());
    }

    @Test
    public void testRevealMark() {
        Mark mark = new Mark(0, 0, true);
        mark.hide();
        mark.reveal();
        assertFalse(mark.isHidden());
    }

    // ========== 4. OBSERVER ==========

    @Test
    public void testObserverNotifiedOnFear() {
        Mark mark = new Mark(0, 0, true);
        int[] received = {-1};
        mark.addObserver(newStability -> received[0] = newStability);
        mark.takeFear(25);
        assertEquals(75, received[0]);
    }

    @Test
    public void testMultipleObserversAllNotified() {
        Mark mark = new Mark(0, 0, true);
        int[] a = {-1}, b = {-1};
        mark.addObserver(v -> a[0] = v);
        mark.addObserver(v -> b[0] = v);
        mark.takeFear(10);
        assertEquals(90, a[0]);
        assertEquals(90, b[0]);
    }

    // ========== 5. SET STABILITY / SET POSITION ==========

    @Test
    public void testSetStability() {
        Mark mark = new Mark(0, 0, true);
        mark.setStability(50);
        assertEquals(50, mark.getStability());
    }

    @Test
    public void testSetPosition() {
        Mark mark = new Mark(0, 0, true);
        mark.setPosition(300, 400);
        assertEquals(300f, mark.getX(), 0.001f);
        assertEquals(400f, mark.getY(), 0.001f);
    }
}
