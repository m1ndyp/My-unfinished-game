package sk.stu.fiit.parallelechoes.logic;

public class NormalChaseStrategy implements ChaseStrategy {
    @Override
    public void update(Shadow shadow, float delta) {
        shadow.chase(delta);
    }
}
