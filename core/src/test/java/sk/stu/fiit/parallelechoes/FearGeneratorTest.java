package sk.stu.fiit.parallelechoes;

import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.FearGenerator;
import sk.stu.fiit.parallelechoes.logic.Mark;

import static org.junit.Assert.*;

public class FearGeneratorTest {

    // ========== 1. START/STOP ==========

    @Test
    public void testFearGeneratorStartsAndStops() throws InterruptedException {
        Mark mark = new Mark(100, 100, true);
        FearGenerator generator = new FearGenerator(mark);

        generator.setInterval(0.1f);
        generator.start();
        Thread.sleep(50);
        generator.stop();
    }

    @Test
    public void testDoubleStartDoesNothing() throws InterruptedException {
        Mark mark = new Mark(100, 100, true);
        FearGenerator generator = new FearGenerator(mark);

        generator.setInterval(0.1f);
        generator.start();
        generator.start();
        Thread.sleep(50);
        generator.stop();
    }

    // ========== 2. PASÍVNY DAMAGE ==========

    @Test
    public void testFearGeneratorReducesStability() throws InterruptedException {
        Mark mark = new Mark(100, 100, true);
        FearGenerator generator = new FearGenerator(mark);

        generator.setInterval(0.1f);
        generator.start();
        Thread.sleep(350);
        generator.stop();

        assertTrue(mark.getStability() < 100);
    }

    @Test
    public void testFearGeneratorSkipsHiddenMark() throws InterruptedException {
        Mark mark = new Mark(100, 100, true);
        FearGenerator generator = new FearGenerator(mark);

        mark.hide();
        generator.setInterval(0.1f);
        generator.start();
        Thread.sleep(350);
        generator.stop();

        assertEquals(100, mark.getStability());
    }

    @Test
    public void testFearGeneratorAfterStop() throws InterruptedException {
        Mark mark = new Mark(100, 100, true);
        FearGenerator generator = new FearGenerator(mark);

        generator.setInterval(0.1f);
        generator.start();
        Thread.sleep(150);
        generator.stop();

        int stabilityAfterStop = mark.getStability();
        Thread.sleep(300);

        assertEquals(stabilityAfterStop, mark.getStability()); // žiadna zmena
    }
}
