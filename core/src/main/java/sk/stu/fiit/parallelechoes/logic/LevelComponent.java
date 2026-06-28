package sk.stu.fiit.parallelechoes.logic;


import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import java.util.List;

public interface LevelComponent {
    List<Rectangle> getWalls(WorldType worldType);

    Vector2 getSpawnPoint(WorldType worldType);

    List<Character> getStartingCharacters();

    List<Shadow> getShadows();

    List<Interactable> getInteractables();

    String getDescription();

    List<ShadowConfig> getShadowConfigs();
}
