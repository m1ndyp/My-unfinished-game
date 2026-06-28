package sk.stu.fiit.parallelechoes.logic;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.logging.Logger;

public class Mirror implements Interactable {
    private boolean isActive;
    private float x, y;
    private int targetLevel;
    private static final Logger logger = Logger.getLogger(Mirror.class.getName());
    private Texture texture;

    public Mirror(float x, float y, int targetLevel) {
        this(x, y, targetLevel, false);
    }

    public Mirror(float x, float y, int targetLevel, boolean forTest)
    {
        this.x = x;
        this.y = y;
        this.targetLevel = targetLevel;
        this.isActive = true;
        if(!forTest)
            this.texture = new Texture("mirror.png");
    }

    @Override
    public void interact(Character by) {
        if (isActive && by instanceof Mark) {
            logger.info("Mirror activated, transitioning to level " + targetLevel);
            EventBus.getInstance().publish(new Event<>("level.change", targetLevel));
        }
    }

    public void breakMirror() {
        isActive = false;
        logger.warning("Mirror is broken!");
    }

    public void repair() {
        isActive = true;
        logger.info("Mirror is repaired");
    }

    public float getX() { return x; }
    public float getY() { return y; }

    @Override
    public void render(SpriteBatch batch) {
        if(texture !=null)
            batch.draw(texture, x, y, 50, 50);
    }

    @Override
    public void dispose() {
        if (texture != null)
            texture.dispose();
    }

    public boolean isActive() { return isActive; }
}
