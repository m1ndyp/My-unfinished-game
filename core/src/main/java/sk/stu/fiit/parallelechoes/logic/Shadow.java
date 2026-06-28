package sk.stu.fiit.parallelechoes.logic;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class Shadow {
    protected String name;
    protected float x,y;
    protected float speed;
    protected int health;
    protected Mark target;
    protected Texture texture;
    protected int damage;
    protected List<ShadowAbility> abilities = new ArrayList<>();
    private boolean retreating = false;
    protected ChaseStrategy chaseStrategy = new NormalChaseStrategy();
    private static final Logger logger = Logger.getLogger(Shadow.class.getName());
    protected float spawnX, spawnY;

    public Shadow(String name, float x, float y,  Mark target, int damage, String texturePath, boolean forTest)
    {
        if (!forTest) {
            this.texture = new Texture(texturePath);
        }
        this.name = name;
        this.x = x;
        this.y = y;
        this.target = target;
        this.damage = damage;
        this.health = 100;
        this.speed = 50;
        abilities.add(new BasicAttack(this));
    }

    public void update(float delta)
    {
        chaseStrategy.update(this, delta);
        if(target != null)
        {
            for(ShadowAbility ability : abilities)
            {
                ability.execute(target);
            }
        }
    }

    public void render(SpriteBatch batch)
    {
        if (texture != null)
            batch.draw(texture, x, y, 64, 64);
    }

    public void chase(float delta) {
        if (target == null) {
            return;
        }
        float dx = target.getX() - x;
        float dy = target.getY() - y;
        float distance = (float) Math.sqrt(dx * dx + dy * dy);

        if (distance > 0) {
            float direction = retreating ? -1 : 1;
            x += (dx / distance) * speed * delta * direction;
            y += (dy / distance) * speed * delta * direction;
        }
    }

    public void moveTowards(float tx, float ty, float speed, float delta) {
        float dx = tx - x;
        float dy = ty - y;
        float distance = (float) Math.sqrt(dx * dx + dy * dy);
        if (distance > 0) {
            x += (dx / distance) * speed * delta;
            y += (dy / distance) * speed * delta;
        }
    }

    public void setChaseStrategy(ChaseStrategy strategy) {
        this.chaseStrategy = strategy;
    }

    public void takeDamage(int damage, String source)
    {
        health -= damage;
        System.out.println(name + " took" + damage + " damage from" + source + ". Health: " + health);
    }

    public void takeDamage(int damage) {
        health -= damage;
        logger.info(name + " took " + damage + " damage. Health: " + health);
    }

    public void attack()
    {
        if (target == null) return;
        if(target.isHidden())
        {
            logger.warning(name + "cannot find Mark");
            return;
        }

        float dx = target.getX() - x;
        float dy = target.getY() - y;
        float distance = (float) Math.sqrt(dx * dx + dy * dy);

        if(distance > 50)
        {
            logger.info(name + " is too far to attack");
            return;
        }

        target.takeFear(damage);
        logger.info(name + " attacks" + damage + "stability. Remaining:" + target.getStability());
    }

    public void dispose() {
        if (texture != null)
            texture.dispose();
    }

    public void setRetreating(boolean retreating) {
        this.retreating = retreating;
    }

    public boolean isRetreating() {
        return retreating;
    }

    public boolean isAlive()
    {
        return health > 0;
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public float getSpeed() { return speed; }
    public String getName() { return name; }
    public int getHealth() { return health; }
    public Mark getTarget() { return target; }
    public int getDamage() { return damage; }
    public void setTarget(Mark target) { this.target = target; }

    public abstract String getType();
    public List<ShadowAbility> getAbilities() { return abilities; }

    public void setSpawnPoint(float x, float y) {
        this.spawnX = x;
        this.spawnY = y;
    }
    public float getSpawnX() { return spawnX; }
    public float getSpawnY() { return spawnY; }
}
