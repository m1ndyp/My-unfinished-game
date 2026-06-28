package sk.stu.fiit.parallelechoes.logic;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Rectangle;


import java.util.Collections;
import java.util.List;

public class WallComponent implements LevelComponent {
    private final Rectangle wall;
    private final WorldType applicableWorld;

    public WallComponent(Rectangle wall, WorldType applicableWorld) {
        this.wall = wall;
        this.applicableWorld = applicableWorld;
    }

    @Override
    public List<Rectangle> getWalls(WorldType worldType) {
        if (applicableWorld == null || applicableWorld == worldType)
        {
            return Collections.singletonList(wall);
        }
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
        return Collections.emptyList();
    }

    @Override
    public List<Interactable> getInteractables() {
        return Collections.emptyList();
    }

    @Override
    public String getDescription() {
        return "Wall at " + wall;
    }

    @Override
    public List<ShadowConfig> getShadowConfigs() {
        return Collections.emptyList();
    }
}
