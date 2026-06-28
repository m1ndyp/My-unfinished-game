package sk.stu.fiit.parallelechoes.logic;

public class MediumShadow extends Shadow {

    public MediumShadow(float x, float y, Mark target) {
        this(x, y, target, false);
    }

    public MediumShadow(float x, float y, Mark target, boolean forTest) {
        super("Medium Shadow", x, y, target, 10, "shadow.png", forTest);
        this.speed = 60;
        this.health = 100;
    }

    @Override
    public void update(float delta) {
        chase(delta);
        if (Math.random() < 0.05) {
            attack();
        }
    }

    @Override
    public String getType() {
        return "MEDIUM";
    }
}
