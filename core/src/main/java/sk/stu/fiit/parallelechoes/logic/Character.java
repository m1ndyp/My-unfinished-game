package sk.stu.fiit.parallelechoes.logic;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.*;
import com.badlogic.gdx.math.Rectangle;


public abstract class Character {
    protected Texture texture;
    protected float x, y;
    protected float newX, newY;
    protected float speed = 80;
    protected boolean isActive = true;
    protected boolean isAlive = true;

    public Character(String textureFile, float x, float y)
    {
        if(textureFile != null)
            this.texture = new Texture(textureFile);
        this.x = x;
        this.y = y;
    }

    public void render(SpriteBatch batch)
    {
        if (texture != null)
            batch.draw(texture, x, y, 96, 144);
    }

    public boolean checkCollision(float newX, float newY, Rectangle[] walls) {
        Rectangle newPosition = new Rectangle(newX, newY, 32, 32);
        for (Rectangle wall : walls) {
            if (newPosition.overlaps(wall)) return false;
        }
        return true;
    }

    public void move(float delta, Rectangle[] walls)
    {
        newX = x;
        newY = y;
        if(Gdx.input.isKeyPressed(Input.Keys.D))
            newX += speed * delta;
        if(Gdx.input.isKeyPressed(Input.Keys.W))
            newY += speed * delta;
        if(Gdx.input.isKeyPressed(Input.Keys.A))
            newX -= speed * delta;
        if(Gdx.input.isKeyPressed(Input.Keys.S))
            newY -= speed * delta;

        if(checkCollision(newX, y, walls))
            x = newX;
        if(checkCollision(x, newY, walls))
            y = newY;
    }
    public void dispose()
    {
        if (texture != null)
            texture.dispose();
    }

    public boolean isActive() {
        return isActive;
    }
    public boolean isAlive() {return isAlive;}

    public void setActive(boolean active) {
        this.isActive = active;
    }

    public float getX() {return x;}
    public float getY() {return y;}

    public void setPosition(float newX, float newY) {
        this.x = newX;
        this.y = newY;
    }
}
