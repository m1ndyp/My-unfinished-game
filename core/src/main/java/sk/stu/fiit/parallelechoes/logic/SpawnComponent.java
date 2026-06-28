package sk.stu.fiit.parallelechoes.logic;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import java.util.Collections;
import java.util.List;

 public class SpawnComponent implements LevelComponent {

    private final Vector2 position;
    private final WorldType worldType;

    public SpawnComponent(Vector2 position, WorldType worldType) {
        this.position = position;
        this.worldType = worldType;
    }

    @Override
    public List<Rectangle> getWalls(WorldType worldType) {
        return Collections.emptyList();
    }

    @Override
    public Vector2 getSpawnPoint(WorldType worldType) {
        return (worldType == this.worldType) ? position : null;
    }

    @Override
    public List<Character> getStartingCharacters() {
        return Collections.emptyList();
    }

    @Override
    public List<Shadow> getShadows() {
        return Collections.emptyList();
    }

    @Override
    public List<Interactable> getInteractables() {
        return Collections.emptyList();
    }

    @Override
    public String getDescription() {
        return "Spawn point for " + worldType;
    }

    @Override
    public List<ShadowConfig> getShadowConfigs() {
        return Collections.emptyList();
    }
}
