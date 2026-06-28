package sk.stu.fiit.parallelechoes.logic;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import java.util.Collections;
import java.util.List;

public class InteractableComponent implements LevelComponent {
    private final Interactable interactable;

    public InteractableComponent(Interactable interactable) {
        this.interactable = interactable;
    }

    @Override
    public List<Interactable> getInteractables() {
        return Collections.singletonList(interactable);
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
        return Collections.emptyList();
    }


    @Override
    public String getDescription() {
        return interactable.getClass().getSimpleName();
    }

    @Override
    public List<ShadowConfig> getShadowConfigs() {
        return Collections.emptyList();
    }
}
