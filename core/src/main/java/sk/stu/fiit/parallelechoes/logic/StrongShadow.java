package sk.stu.fiit.parallelechoes.logic;

public class StrongShadow extends Shadow {

    public StrongShadow(float x, float y, Mark target) {
        this(x, y, target, false);
    }

    public StrongShadow(float x, float y, Mark target, boolean forTest) {
        super("Strong Shadow", x, y, target, 20, "shadow.png", forTest);
        this.speed = 90;
        this.health = 200;
    }

    @Override
    public void update(float delta) {
        chase(delta);
        if (Math.random() < 0.1) {
            attack();
        }
    }

    @Override
    public String getType() {
        return "STRONG";
    }
}
