package sk.stu.fiit.parallelechoes.logic;

public class AuraShadow extends Shadow {
    private float timeSinceLastAttack = 0f;
    private static final float ATTACK_INTERVAL = 3.0f;

    public AuraShadow(float x, float y, Mark target) {
        this(x, y, target, false);
    }

    public AuraShadow(float x, float y, Mark target, boolean forTest) {
        super("Aura Shadow", x, y, target, 0, "shadow.png", forTest);
        this.speed = 10;
        this.health = 150;

        abilities.clear();
        ShadowAbility basic = new BasicAttack(this);
        ShadowAbility withAura = new FearAuraDecorator(basic, this, 15f, 1);
        abilities.add(withAura);
    }

    @Override
    public void update(float delta) {
        chaseStrategy.update(this, delta);
        if (target != null) {
            for (ShadowAbility ability : abilities) {
                ability.execute(target);
            }
        }

        timeSinceLastAttack += delta;
        if (timeSinceLastAttack >= ATTACK_INTERVAL) {
            timeSinceLastAttack = 0f;
            attack();
        }
    }

    @Override
    public String getType() { return "AURA"; }
}
