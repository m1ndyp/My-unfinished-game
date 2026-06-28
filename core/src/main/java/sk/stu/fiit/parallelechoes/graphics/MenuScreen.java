package sk.stu.fiit.parallelechoes.graphics;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;


public class MenuScreen implements Screen {
    private SpriteBatch batch;
    private ShapeRenderer shapeRenderer;
    private BitmapFont titleFont;
    private BitmapFont buttonFont;
    private Game game;

    public MenuScreen(Game game)
    {
        this.game = game;
    }

    @Override
    public void show() {
        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();
        titleFont = new BitmapFont();
        titleFont.getData().setScale(3f);
        titleFont.setColor(Color.WHITE);
        buttonFont = new BitmapFont();
        buttonFont.getData().setScale(2f);
    }

    @Override
    public void render(float v) {
        Gdx.gl.glClearColor(0.05f, 0.05f, 0.05f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(Color.DARK_GRAY);
        shapeRenderer.rect(220, 200, 200, 50);

        shapeRenderer.setColor(Color.DARK_GRAY);
        shapeRenderer.rect(220, 120, 200, 50);

        shapeRenderer.end();

        batch.begin();

        titleFont.draw(batch, "Parallel Echoes", 150 ,400);

        buttonFont.draw(batch, "PLAY", 290, 235);
        buttonFont.draw(batch, "EXIT", 290, 155);
        batch.end();

        handleInput();
    }

    private void handleInput()
    {
        if(Gdx.input.justTouched())
        {
            float x = Gdx.input.getX();
            float y = Gdx.graphics.getHeight() - Gdx.input.getY();

            if(x >= 220 && x <=420 && y>=200 && y <= 250)
            {
                game.setScreen(new GameScreen(1));
            }

            if (x >= 220 && x <= 420 && y >= 120 && y <= 170) {
                Gdx.app.exit();
            }
        }


    }

    @Override
    public void resize(int i, int i1) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        batch.dispose();
        shapeRenderer.dispose();
        titleFont.dispose();
        buttonFont.dispose();
    }
}
