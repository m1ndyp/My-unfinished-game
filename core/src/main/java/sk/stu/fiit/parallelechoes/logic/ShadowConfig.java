package sk.stu.fiit.parallelechoes.logic;

public class ShadowConfig {
    private final String className;
    private final float x, y;

    public ShadowConfig(String className, float x, float y) {
        this.className = className;
        this.x = x;
        this.y = y;
    }

    public String getClassName() { return className; }
    public float getX() { return x; }
    public float getY() { return y; }
}
