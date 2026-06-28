package sk.stu.fiit.parallelechoes.logic;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import java.util.Collections;
import java.util.List;

public class ShadowComponent implements LevelComponent {
    private final ShadowConfig config;

    public ShadowComponent(ShadowConfig config) {
        this.config = config;
    }

    @Override
    public List<ShadowConfig> getShadowConfigs() {
        return Collections.singletonList(config);
    }

    @Override
    public List<Rectangle> getWalls(WorldType worldType) {
        return Collections.emptyList();
    }

    @Override
    public Vector2 getSpawnPoint(WorldType worldType) {
        return null;
    }

    @Override
    public List<Character> getStartingCharacters() {
        return Collections.emptyList();
    }

    @Override
    public List<Shadow> getShadows() {
        return Collections.emptyList(); // shadows sa vytvárajú v GameScreen
    }

    @Override
    public List<Interactable> getInteractables() {
        return Collections.emptyList();
    }

    @Override
    public String getDescription() {
        return "";
    }
}
