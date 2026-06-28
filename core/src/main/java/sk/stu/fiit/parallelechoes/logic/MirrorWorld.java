package sk.stu.fiit.parallelechoes.logic;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.ArrayList;
import java.util.List;

public class MirrorWorld extends World {
    private List<Shadow> shadows = new ArrayList<>();

    public MirrorWorld(CompositeLevel level, Mark mark) {
        super(WorldType.MIRROR, level);
        EventBus.getInstance().subscribe("light.changed", (Event<Boolean> event) -> {
            boolean lightOn = event.getData();
            for(Shadow shadow : shadows)
            {
                if(lightOn)
                {
                    shadow.setRetreating(true);
                } else {
                    shadow.setRetreating(false);
                }
            }
        });
    }

    public void addShadow(Shadow shadow) {
        shadows.add(shadow);
    }

    @Override
    public void update(float delta) {
        shadows.stream()
            .filter(Shadow::isAlive)
            .forEach(s -> s.update(delta));
    }

    @Override
    public void render(SpriteBatch batch) {
        super.render(batch);
        shadows.forEach(s -> s.render(batch));
    }

    @Override
    public String getDescription() {
        return "Mirror World - Shadows are watching";
    }

    public List<Shadow> getShadows() {
        return shadows;
    }
}
