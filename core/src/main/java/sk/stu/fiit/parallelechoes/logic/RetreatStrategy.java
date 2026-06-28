package sk.stu.fiit.parallelechoes.logic;

public class RetreatStrategy implements ChaseStrategy {
    private final float targetX, targetY;
    private static final float STOP_DISTANCE = 10f;

    public RetreatStrategy(float targetX, float targetY) {
        this.targetX = targetX;
        this.targetY = targetY;
    }

    @Override
    public void update(Shadow shadow, float delta) {
        float dx = targetX - shadow.getX();
        float dy = targetY - shadow.getY();
        float distance = (float) Math.sqrt(dx * dx + dy * dy);

        if (distance > STOP_DISTANCE) {
            float speed = shadow.getSpeed();
            shadow.moveTowards(targetX, targetY, shadow.getSpeed(), delta);
        }
    }
}
