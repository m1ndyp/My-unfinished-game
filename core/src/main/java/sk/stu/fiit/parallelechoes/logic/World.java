package sk.stu.fiit.parallelechoes.logic;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.ArrayList;
import java.util.List;

public class World {
    protected WorldType type;
    protected CompositeLevel level;
    protected List<sk.stu.fiit.parallelechoes.logic.Character> characters;

    public World(WorldType type, CompositeLevel compositeLevel)
    {
        this.type = type;
        this.level = compositeLevel;
        this.characters = new ArrayList<sk.stu.fiit.parallelechoes.logic.Character>();
    }

    public void addCharacter(sk.stu.fiit.parallelechoes.logic.Character character)
    {
        characters.add(character);
    }

    public List<Character> getCharacters()
    {
        return characters;
    }

    public WorldType getType()
    {
        return type;
    }

    public void render(SpriteBatch batch)
    {
        characters.stream().filter(c->c.isAlive()).forEach(c->c.render(batch));
    }

    public void update(float delta){}

    public String getDescription() {
        return null;
    }
}
