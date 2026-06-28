package sk.stu.fiit.parallelechoes.logic;

public class WeakShadow extends Shadow {

    public WeakShadow(float x, float y, Mark target) {
        this(x, y, target, false);
    }

    public WeakShadow(float x, float y, Mark target, boolean forTest) {
        super("Weak Shadow", x, y, target, 5, "shadow.png", forTest);
        this.speed = 30f;
        this.health = 50;

    }
    @Override
    public String getType() { return "Weak"; }
}
