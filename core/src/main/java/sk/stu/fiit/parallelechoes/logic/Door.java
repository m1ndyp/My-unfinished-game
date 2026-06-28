package sk.stu.fiit.parallelechoes.logic;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.logging.Logger;

public class Door implements Interactable {

    private boolean isLocked, isOpen;
    private float x,y;
    private int targetLevel;
    private static final Logger logger =  Logger.getLogger(Door.class.getName());
    private Texture texture;

    public Door(float x, float y, int targetLevel) {
        this(x, y, targetLevel, false);
    }

    public Door(float x, float y, int targetLevel, boolean forTest) {
        this.x = x;
        this.y = y;
        this.targetLevel = targetLevel;
        this.isLocked = false;
        this.isOpen = false;
        if(!forTest)
            this.texture = new Texture("door.jpg");
    }

    public void open()
    {
        if(!isLocked)
        {
            isOpen = true;
            logger.info("Door opening to level " + targetLevel);
            EventBus.getInstance().publish(new Event<>("level.change", targetLevel));
        }
        else
            logger.warning("Door is locked");
    }

    public void close()
    {
        isOpen = false;
        logger.info("Closing Door");
    }

    public void lock()
    {
        isLocked = true;
        logger.info("Door locked");
    }

    public void unlock()
    {
        isLocked = false;
        logger.info("Door unlocked");
    }


    @Override
    public void interact(Character by) {
        if(isOpen)
            close();
        else
            open();
    }

    public float getX() { return x; }
    public float getY() { return y; }

    @Override
    public void render(SpriteBatch batch) {
        if (texture != null)
            batch.draw(texture, x, y, 48, 100);
    }

    @Override
    public void dispose() {
        if (texture != null)
            texture.dispose();
    }

    public boolean isLocked(){return isLocked;}
    public boolean isOpen(){return isOpen;}
}
