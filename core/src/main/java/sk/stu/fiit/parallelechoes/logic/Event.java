package sk.stu.fiit.parallelechoes.logic;

public class Event<T> {
    private final String type;
    private final T data;

    public Event(String type, T data) {
        this.type = type;
        this.data = data;
    }

    public String getType()
    {
        return type;
    }

    public T getData()
    {
        return data;
    }
}
