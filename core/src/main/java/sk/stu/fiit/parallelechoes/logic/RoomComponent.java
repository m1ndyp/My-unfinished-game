package sk.stu.fiit.parallelechoes.logic;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Rectangle;

import java.util.ArrayList;
import java.util.List;

public class RoomComponent implements LevelComponent {
    private final String name;
    private final List<LevelComponent> children = new ArrayList<>();

    public RoomComponent(String name) {
        this.name = name;
    }

    public void add(LevelComponent component) {
        children.add(component);
    }

    public void remove(LevelComponent component) {
        children.remove(component);
    }

    @Override
    public List<com.badlogic.gdx.math.Rectangle> getWalls(WorldType worldType) {
        List<Rectangle> walls = new ArrayList<>();
        for (LevelComponent child : children) {
            walls.addAll(child.getWalls(worldType));
        }
        return walls;
    }

    @Override
    public Vector2 getSpawnPoint(WorldType worldType) {
        for (LevelComponent child : children)
        {
            Vector2 spawnPoint = child.getSpawnPoint(worldType);
            if (spawnPoint != null) return spawnPoint;
        }
        return null;
    }

    @Override
    public List<sk.stu.fiit.parallelechoes.logic.Character> getStartingCharacters() {
        List<Character> chars = new ArrayList<>();
        for (LevelComponent child : children) {
            chars.addAll(child.getStartingCharacters());
        }
        return chars;
    }

    @Override
    public List<Shadow> getShadows() {
        List<Shadow> shadows = new ArrayList<>();
        for (LevelComponent child : children) {
            shadows.addAll(child.getShadows());
        }
        return shadows;
    }

    @Override
    public List<Interactable> getInteractables() {
        List<Interactable> interactables = new ArrayList<>();
        for (LevelComponent child : children) {
            interactables.addAll(child.getInteractables());
        }
        return interactables;
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder("Room: " + name + "\n");
        for (LevelComponent child : children) {
            sb.append("  - ").append(child.getDescription()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public List<ShadowConfig> getShadowConfigs() {
        List<ShadowConfig> configs = new ArrayList<>();
        for (LevelComponent child : children) {
            configs.addAll(child.getShadowConfigs());
        }
        return configs;
    }
}
