package sk.stu.fiit.parallelechoes.graphics;

import com.badlogic.gdx.Game;
import sk.stu.fiit.parallelechoes.logic.Event;
import sk.stu.fiit.parallelechoes.logic.EventBus;

public class Main extends Game {
    @Override
    public void create() {
        EventBus.getInstance().subscribe("level.change", (Event<Integer> event) -> {
            int nextLevel = event.getData();
            if (nextLevel >= 1 && nextLevel <= 2) {
                setScreen(new GameScreen(nextLevel));
            }
        });
        setScreen(new MenuScreen(this));
    }
}
