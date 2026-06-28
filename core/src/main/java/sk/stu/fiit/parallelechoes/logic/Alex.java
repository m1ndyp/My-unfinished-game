package sk.stu.fiit.parallelechoes.logic;

public class Alex extends Character {

    public Alex(float x, float y, boolean forTest) {
        super(forTest ? null : "alex.png", x, y);
    }

    @Override
    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
    }

}
