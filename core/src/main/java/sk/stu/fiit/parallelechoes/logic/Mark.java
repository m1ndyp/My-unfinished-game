package sk.stu.fiit.parallelechoes.logic;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.ArrayList;
import java.util.List;

public class Mark extends Character {
    private int stability;
    private boolean isHidden;
    private List<StabilityObserver> observers = new ArrayList<>();
    public Mark(float x, float y, boolean forTest) {
        super(forTest ? null :"Mark.png", x, y);
        this.stability = 100;
        this.isHidden = false;
    }

    @Override
    public void render(SpriteBatch batch) {
        if (!isHidden && texture != null)
            batch.draw(texture, x, y, 96, 144);
    }

    public int getStability() {
        return stability;
    }

    public boolean isHidden()
    {
        return isHidden;
    }

    public void addObserver(StabilityObserver observer)
    {
        observers.add(observer);
    }

    private void notifyStabilityChanged(int newStability)
    {
        observers.forEach(observer -> observer.onStabilityChanged(newStability));
    }

    public void takeFear(int amount) {
        if (amount > 0)
            this.stability = Math.max(0, this.stability - amount);

        notifyStabilityChanged(this.stability);

        if (this.stability == 0) {
            throw new StabilityZeroException();
        }
    }

    public void hide()
    {
        this.isHidden = true;
    }

    public void reveal()
    {
        this.isHidden = false;
    }

    public float getX(){return x;}
    public float getY(){return y;}

    @Override
    public void setPosition(float x, float y)
    {
        this.x = x;
        this.y = y;
    }

    public void setStability(int markStability) {
        this.stability = markStability;
    }
}
