package sk.stu.fiit.parallelechoes.logic;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import java.util.List;


public class CompositeLevel {
    private final int id;
    private final RoomComponent rootRoom;

    public CompositeLevel(int id) {
        this(id, false);
    }

    public CompositeLevel(int id, boolean forTest) {
        this.id = id;
        this.rootRoom = new RoomComponent("Level " + id);
        if (!forTest) {
            buildLevel();
        } else {
            buildLevelForTest(id);
        }
    }

    private void buildLevel()
    {
        if(id == 1)
        {
            RoomComponent mainRoom = new RoomComponent("Main room");
            mainRoom.add(new WallComponent(new Rectangle(0, 0, 640, 10), null)); // bottom для всех
            mainRoom.add(new WallComponent(new Rectangle(0, 0, 50, 480), null)); // left
            mainRoom.add(new WallComponent(new Rectangle(0, 350, 640, 10), null)); // top
            mainRoom.add(new WallComponent(new Rectangle(540, 0, 10, 480), null)); // right
            mainRoom.add(new WallComponent(new Rectangle(275, 0, 10, 480), WorldType.REALITY));
            mainRoom.add(new WallComponent(new Rectangle(290, 0, 10, 480), WorldType.MIRROR));

            mainRoom.add(new SpawnComponent(new Vector2(150, 140), WorldType.REALITY));
            mainRoom.add(new SpawnComponent(new Vector2(490, 140), WorldType.MIRROR));

            mainRoom.add(new InteractableComponent(new Door(200, 335, 2)));
            mainRoom.add(new InteractableComponent(new Mirror(500, 350, 2)));

            rootRoom.add(mainRoom);
        } else if(id == 2)
        {
            RoomComponent mainRoom = new RoomComponent("Hallway");

            mainRoom.add(new WallComponent(new Rectangle(0, 0, 640, 10), null)); // bottom для всех
            mainRoom.add(new WallComponent(new Rectangle(0, 0, 50, 480), null)); // left
            mainRoom.add(new WallComponent(new Rectangle(0, 350, 640, 10), null)); // top
            mainRoom.add(new WallComponent(new Rectangle(540, 0, 10, 480), null)); // right
            mainRoom.add(new WallComponent(new Rectangle(275, 0, 10, 480), WorldType.REALITY));
            mainRoom.add(new WallComponent(new Rectangle(290, 0, 10, 480), WorldType.MIRROR));

            mainRoom.add(new SpawnComponent(new Vector2(200, 335), WorldType.REALITY));
            mainRoom.add(new SpawnComponent(new Vector2(500, 390), WorldType.MIRROR));

            mainRoom.add(new InteractableComponent(new Closet(365, 350, false)));

            mainRoom.add(new ShadowComponent(new ShadowConfig("AuraShadow", 490, 100)));

            rootRoom.add(mainRoom);
        }
    }

    private void buildLevelForTest(int id) {
        if (id == 1) {
            RoomComponent mainRoom = new RoomComponent("Main room");
            mainRoom.add(new WallComponent(new Rectangle(0, 0, 640, 10), null));
            mainRoom.add(new WallComponent(new Rectangle(0, 0, 50, 480), null));
            mainRoom.add(new SpawnComponent(new Vector2(150, 140), WorldType.REALITY));
            mainRoom.add(new SpawnComponent(new Vector2(490, 140), WorldType.MIRROR));
            mainRoom.add(new InteractableComponent(new Door(200, 335, 2, true)));
            mainRoom.add(new ShadowComponent(new ShadowConfig("WeakShadow", 300, 300)));
            rootRoom.add(mainRoom);
        } else if (id == 2) {
            RoomComponent mainRoom = new RoomComponent("Hallway");
            mainRoom.add(new WallComponent(new Rectangle(0, 0, 640, 10), null));
            mainRoom.add(new SpawnComponent(new Vector2(200, 335), WorldType.REALITY));
            mainRoom.add(new SpawnComponent(new Vector2(500, 390), WorldType.MIRROR));
            mainRoom.add(new ShadowComponent(new ShadowConfig("WeakShadow", 490, 100)));
            rootRoom.add(mainRoom);
        }
    }

    public Vector2 getSpawnPoint(WorldType worldType) {
        return rootRoom.getSpawnPoint(worldType);
    }

    public Rectangle[] getAlexWalls() {
        return rootRoom.getWalls(WorldType.REALITY).toArray(new Rectangle[0]);
    }

    public Rectangle[] getMarkWalls() {
        return rootRoom.getWalls(WorldType.MIRROR).toArray(new Rectangle[0]);
    }

    public List<Shadow> getShadows() {
        return rootRoom.getShadows();
    }

    public List<Interactable> getInteractables() {
        return rootRoom.getInteractables();
    }

    public void printStructure() {
        System.out.println(rootRoom.getDescription());
    }

    public List<ShadowConfig> getShadowConfigs() {
        return rootRoom.getShadowConfigs();
    }
}
