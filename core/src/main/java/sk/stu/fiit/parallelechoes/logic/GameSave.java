package sk.stu.fiit.parallelechoes.logic;

import java.io.Serializable;

public class GameSave implements Serializable {
    private static final long serialVersionUID = 1L;

    private float alexX, alexY;
    private float markX, markY;
    private int markStability;
    private boolean markHidden;

    public GameSave(float alexX, float alexY, float markX, float markY,
                    int markStability, boolean markHidden)
    {
        this.alexX = alexX;
        this.alexY = alexY;
        this.markX = markX;
        this.markY = markY;
        this.markStability = markStability;
        this.markHidden = markHidden;
    }

    public float getAlexX() { return alexX; }
    public float getAlexY() { return alexY; }
    public float getMarkX() { return markX; }
    public float getMarkY() { return markY; }
    public int   getMarkStability() { return markStability; }
    public boolean isMarkHidden() { return markHidden; }
}
