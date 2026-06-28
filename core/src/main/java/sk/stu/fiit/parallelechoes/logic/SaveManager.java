package sk.stu.fiit.parallelechoes.logic;

import java.io.*;
import java.util.logging.Logger;

public class SaveManager {
    private static final String SAVE_FILE = "savegame.dat";
    private static final Logger logger = Logger.getLogger(SaveManager.class.getName());

    private SaveManager() {}

    public static void save(Alex alex, Mark mark) throws FileNotFoundException {
        GameSave gameSave = new GameSave(alex.getX(), alex.getY(),
        mark.getX(), mark.getY(), mark.getStability(), mark.isHidden());

        try (ObjectOutputStream oos =
                 new ObjectOutputStream(new FileOutputStream(SAVE_FILE))) {
            oos.writeObject(gameSave);
            logger.info("Game saved: " + gameSave);
        }
        catch (IOException e)
        {
            logger.warning("Save failed: " + e.getMessage());
        }
    }

    public static GameSave load()
    {
        try (ObjectInputStream ois =
                 new ObjectInputStream(new FileInputStream(SAVE_FILE)))
        {
            GameSave save = (GameSave) ois.readObject();
            logger.info("Game loaded: " + save);
            return save;
        }
        catch (IOException | ClassNotFoundException e) {
            logger.warning("Load failed: " + e.getMessage());
            return null;
        }
    }
}
