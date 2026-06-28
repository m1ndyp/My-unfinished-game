package sk.stu.fiit.parallelechoes;

import org.junit.Test;
import org.junit.Before;
import sk.stu.fiit.parallelechoes.logic.Alex;
import sk.stu.fiit.parallelechoes.logic.GameSave;
import sk.stu.fiit.parallelechoes.logic.Mark;
import sk.stu.fiit.parallelechoes.logic.SaveManager;

import java.io.File;
import static org.junit.Assert.*;

public class SaveManagerTest {

    @Before
    public void cleanup() {
        new File("savegame.dat").delete(); // čistý stav pred každým testom
    }

    @Test
    public void testSaveAndLoad() throws Exception {
        Alex alex = new Alex(150, 200, true);
        Mark mark = new Mark(300, 400, true);

        SaveManager.save(alex, mark);
        GameSave save = SaveManager.load();

        assertNotNull(save);
        assertEquals(150f, save.getAlexX(), 0.001f);
        assertEquals(200f, save.getAlexY(), 0.001f);
        assertEquals(300f, save.getMarkX(), 0.001f);
        assertEquals(400f, save.getMarkY(), 0.001f);
        assertEquals(100, save.getMarkStability());
        assertFalse(save.isMarkHidden());
    }

    @Test
    public void testSavePreservesStability() throws Exception {
        Alex alex = new Alex(100, 100, true);
        Mark mark = new Mark(100, 100, true);
        mark.takeFear(40);

        SaveManager.save(alex, mark);
        GameSave save = SaveManager.load();

        assertEquals(60, save.getMarkStability());
    }

    @Test
    public void testSavePreservesHiddenState() throws Exception {
        Alex alex = new Alex(100, 100, true);
        Mark mark = new Mark(100, 100, true);
        mark.hide();

        SaveManager.save(alex, mark);
        GameSave save = SaveManager.load();

        assertTrue(save.isMarkHidden());
    }

    @Test
    public void testLoadReturnsNullWhenNoFile() {
        GameSave save = SaveManager.load();
        assertNull(save);
    }

    @Test
    public void testMultipleSavesOverwrite() throws Exception {
        Alex alex = new Alex(100, 100, true);
        Mark mark = new Mark(100, 100, true);

        SaveManager.save(alex, mark);

        mark.takeFear(50);
        SaveManager.save(alex, mark);

        GameSave save = SaveManager.load();
        assertEquals(50, save.getMarkStability()); // druhý save
    }
}
