package sk.stu.fiit.parallelechoes.logic;

public abstract class ShadowAbilityDecorator implements ShadowAbility {
    protected ShadowAbility wrappedAbility;

    public ShadowAbilityDecorator(ShadowAbility wrappedAbility) {
        this.wrappedAbility = wrappedAbility;
    }

    @Override
    public void execute(Mark target)
    {
        wrappedAbility.execute(target);
    }

    @Override
    public String getName() { return wrappedAbility.getName(); }

    @Override
    public String getDescription() { return wrappedAbility.getDescription(); }

    @Override
    public int getManaCost() { return wrappedAbility.getManaCost(); }
}
