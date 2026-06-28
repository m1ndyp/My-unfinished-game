package sk.stu.fiit.parallelechoes.logic;

public class FearAuraDecorator extends ShadowAbilityDecorator {
    private final Shadow owner;
    private final float radius;
    private final int auraDamage;

    public FearAuraDecorator(ShadowAbility wrappedAbility, Shadow owner, float radius, int auraDamage) {
        super(wrappedAbility);
        this.owner = owner;
        this.radius = radius;
        this.auraDamage = auraDamage;
    }

    @Override
    public void execute(Mark target)
    {
        super.execute(target);
        float dx = target.getX() - owner.getX();
        float dy = target.getY() - owner.getY();
        if (Math.sqrt(dx*dx + dy*dy) <= radius) {
            if (Math.random() < 0.005) {
                target.takeFear(auraDamage);
            }
        }


    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Fear aura in " + radius + " px.";
    }
}
