package sk.stu.fiit.parallelechoes.graphics;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import sk.stu.fiit.parallelechoes.logic.*;
import sk.stu.fiit.parallelechoes.logic.Character;

import java.io.FileNotFoundException;
import java.util.List;
import java.util.logging.Logger;

public class GameScreen implements Screen, StabilityObserver {
    private SpriteBatch batch;
    private Texture realityTexture;
    private Texture mirrorTexture;
    private CompositeLevel currentLevel;
    private boolean controllingAlex = true;
    private RealityWorld realityWorld;
    private MirrorWorld mirrorWorld;
    private Alex alex;
    private Mark mark;
    private static final Logger logger = Logger.getLogger(GameScreen.class.getName());
    private ShapeRenderer shapeRenderer;
    private String notification = "";
    private float notificationTimer = 0f;
    private FearGenerator fearGenerator;
    private BitmapFont font;
    private int currentLevelId;

    public GameScreen(int startLevel) {
        this.currentLevelId = startLevel;
    }

    private void showNotification(String text) {
        notification = text;
        notificationTimer = 2.5f;
    }

    @Override
    public void show() {
        shapeRenderer = new ShapeRenderer();
        batch = new SpriteBatch();
        if(currentLevelId == 1) {
            realityTexture = new Texture("realityworld.jpg");
            mirrorTexture = new Texture("mirrorworld.png");
        } else if(currentLevelId == 2) {
            realityTexture = new Texture("realityworld_lvl2.png");
            mirrorTexture = new Texture("mirrorworld_lvl2.png");
        }

        font = new BitmapFont();
        font.setColor(Color.WHITE);
        currentLevel = new CompositeLevel(currentLevelId);

        Vector2 alexSpawn = currentLevel.getSpawnPoint(WorldType.REALITY);
        Vector2 markSpawn = currentLevel.getSpawnPoint(WorldType.MIRROR);


        alex = new Alex(200, 200, false);
        mark = new Mark(450, 200, false);

        fearGenerator = new FearGenerator(mark);
        fearGenerator.setInterval(30.0f);
        fearGenerator.start();

        mark.addObserver(this);

        realityWorld = new RealityWorld(currentLevel);
        realityWorld.addCharacter(alex);

        mirrorWorld = new MirrorWorld(currentLevel, mark);
        mirrorWorld.addCharacter(mark);

        for (ShadowConfig config : currentLevel.getShadowConfigs()) {
            Shadow s = ShadowFactory.createShadow(
                config.getClassName(), config.getX(), config.getY(), mark);
            if (s != null) {
                s.setSpawnPoint(config.getX(), config.getY());
                mirrorWorld.addShadow(s);
            }
        }

        for (Interactable item : currentLevel.getInteractables()) {
            if (item instanceof Closet) {
                ((Closet) item).setShadows(mirrorWorld.getShadows());
            }
        }
    }

    private void renderHUD()
    {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(Color.GRAY);
        shapeRenderer.rect(420,450,200,15);

        float stabilityPercent = mark.getStability() / 100f;
        if(stabilityPercent > 0.5f)
            shapeRenderer.setColor(Color.GREEN);
        else if(stabilityPercent > 0.2f)
            shapeRenderer.setColor(Color.ORANGE);
        else
            shapeRenderer.setColor(Color.RED);

        shapeRenderer.rect(420, 450, 200 * stabilityPercent, 15);
        shapeRenderer.end();
    }

    @Override
    public void render(float delta) {
        try {
            handleInput(delta);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        realityWorld.update(delta);
        mirrorWorld.update(delta);

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();batch.draw(realityTexture, 0, 0, 320, 480);

        batch.draw(mirrorTexture, 320, 0, 320, 480);


        for (Interactable item : currentLevel.getInteractables()) {
            if (item instanceof Door) {
                ((Door) item).render(batch);
            }
            if (item instanceof Mirror) {
                ((Mirror) item).render(batch);
            }
            if (item instanceof Closet)
            {
                ((Closet) item).render(batch);
            }
        }

        realityWorld.render(batch);
        mirrorWorld.render(batch);

        if(notificationTimer > 0)
        {
            notificationTimer -= delta;
            font.draw(batch, notification, 10, 470);
        }
        batch.end();
        renderHUD();
    }

    private void checkInteraction(Character actor) {
        List<Interactable> interactables = currentLevel.getInteractables();
        for (Interactable interactable : interactables) {
            float dx = actor.getX() - interactable.getX();
            float dy = actor.getY() - interactable.getY();
            float distance = (float) Math.sqrt(dx * dx + dy * dy);
            logger.info(actor.getClass().getSimpleName() +
                " distance to " + interactable.getClass().getSimpleName() +
                ": " + distance);
            if (distance < 60f) {
                interactable.interact(actor);
                return;
            }
        }
    }

    private void handleInput(float delta) throws FileNotFoundException {
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_1)) {
            controllingAlex = true;
            logger.info("Controlling Alex");
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_2)) {
            controllingAlex = false;
            logger.info("Controlling Mark");
        }

        if (controllingAlex)
            alex.move(delta, currentLevel.getAlexWalls());
        else
            mark.move(delta, currentLevel.getMarkWalls());

        if (Gdx.input.isKeyJustPressed(Input.Keys.T)) {
            logger.info("Mark stability: " + mark.getStability());
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.F5)) {
            SaveManager.save(alex, mark);
            showNotification("Game Saved!");
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.F9)) {
            GameSave save = SaveManager.load();
            if (save != null) {
                alex.setPosition(save.getAlexX(), save.getAlexY());
                mark.setPosition(save.getMarkX(), save.getMarkY());
                mark.setStability(save.getMarkStability());
                showNotification("Game Loaded!");
            }
        }
        if(Gdx.input.isKeyJustPressed(Input.Keys.E))
        {
            if(controllingAlex)
                checkInteraction(alex);
            else
                checkInteraction(mark);
        }
    }

    @Override
    public void onStabilityChanged(int newStability) {
        logger.info("Mark stability changed: " + newStability);
        if (newStability <= 20) {
            logger.warning("Mark stability is critical: " + newStability);
        }
    }

    @Override
    public void resize(int width, int height) {}
    @Override
    public void pause() {}
    @Override
    public void resume() {}
    @Override
    public void hide() {}

    @Override
    public void dispose() {
        batch.dispose();
        realityTexture.dispose();
        mirrorTexture.dispose();
        alex.dispose();
        mark.dispose();
        shapeRenderer.dispose();
        font.dispose();
        fearGenerator.stop();
        for (Interactable item : currentLevel.getInteractables()) {
            if (item instanceof Door) {
                ((Door) item).dispose();
            }
            if (item instanceof Mirror) {
                ((Mirror) item).dispose();
            }
            if (item instanceof Closet) {
                ((Closet) item).dispose();
            }
        }
    }
}
