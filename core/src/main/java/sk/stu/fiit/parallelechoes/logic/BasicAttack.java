package sk.stu.fiit.parallelechoes.logic;

public class BasicAttack implements ShadowAbility {
    private final Shadow owner;

    public BasicAttack(Shadow owner) {
        this.owner = owner;
    }

    @Override
    public void execute(Mark target) {
        owner.attack();
    }

    @Override
    public String getName() {
        return "Basic Attack";
    }

    @Override
    public String getDescription() {
        return "Deals " + owner.getDamage() + " damage.";
    }

    @Override
    public int getManaCost() {
        return 0;
    }
}
