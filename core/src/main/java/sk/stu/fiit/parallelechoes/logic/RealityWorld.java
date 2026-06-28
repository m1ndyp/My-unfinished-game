package sk.stu.fiit.parallelechoes.logic;

public class RealityWorld extends World {
    public RealityWorld(CompositeLevel level) {
        super(WorldType.REALITY, level);
    }

    public void update(float delta) {}

    public String getDescription() {
        return "Reality world - you are safe here";
    }
}
