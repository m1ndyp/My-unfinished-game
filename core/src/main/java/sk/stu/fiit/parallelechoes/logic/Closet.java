package sk.stu.fiit.parallelechoes.logic;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;


public class Closet implements Interactable {
    private boolean isOccupied;
    private float x, y;
    private Mark occupant;
    private List<Shadow> shadows = new ArrayList<>();
    private static final Logger logger = Logger.getLogger(Closet.class.getName());
    private Texture texture;

    public Closet(float x, float y, boolean forTest)
    {
        if(!forTest)
            this.texture = new Texture("Closet.png");
        this.x = x;
        this.y = y;
        this.isOccupied = false;
        this.occupant = null;
    }

    public void enter(Mark mark)
    {
        if (!isOccupied) {
            isOccupied = true;
            occupant = mark;
            mark.hide();
            logger.info("Shadows count: " + shadows.size());
            shadows.forEach(s -> {
                logger.info("Setting RetreatStrategy for: " + s.getName());
                s.setChaseStrategy(new RetreatStrategy(s.getSpawnX(), s.getSpawnY()));
            });
        }
        else {
            throw new ClosetOccupiedException();
        }
    }

    public void exit(Mark mark)
    {
        if(isOccupied && occupant == mark)
        {
            isOccupied = false;
            occupant = null;
            mark.reveal();
            shadows.forEach(s->s.setChaseStrategy(new NormalChaseStrategy()));
            logger.info("Mark exits the closet");
        }
    }

    public void interact(Character by)
    {
        if(by instanceof Mark) // preverujeme aby sme interactovali s clasom Mark
        {
            Mark mark = (Mark)by;
            if(isOccupied && occupant == mark)
                exit(mark);
            else {
                try {
                    enter(mark);
                } catch (ClosetOccupiedException e) {
                    logger.warning(e.getMessage());
                }
            }
        } else {
            logger.warning("Only Mark can use the closet");
        }
    }

    @Override
    public float getX() {
        return x;
    }

    @Override
    public float getY() {
        return y;
    }

    @Override
    public void render(SpriteBatch batch) {
        if (texture != null)
            batch.draw(texture, x, y, 60, 100);
    }

    @Override
    public void dispose() {
        if (texture != null)
            texture.dispose();
    }

    public void setShadows(List<Shadow> shadows) {
        this.shadows = shadows;
    }

    public boolean isOccupied() {return isOccupied;}


}
