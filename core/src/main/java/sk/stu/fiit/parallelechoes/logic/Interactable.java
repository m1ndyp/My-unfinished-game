package sk.stu.fiit.parallelechoes.logic;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public interface Interactable {
    void interact(Character by);
    float getX();
    float getY();
    void render(SpriteBatch batch);
    void dispose();
}
