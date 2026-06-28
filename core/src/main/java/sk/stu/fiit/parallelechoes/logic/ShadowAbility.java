package sk.stu.fiit.parallelechoes.logic;

public interface ShadowAbility {
    void execute(Mark target);
    String getName();
    String getDescription();
    int getManaCost();
}
