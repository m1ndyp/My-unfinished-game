package sk.stu.fiit.parallelechoes.logic;

import java.util.*;
import java.util.function.Consumer;

public class EventBus {
    private static final EventBus instance = new EventBus();
    private final Map<String, List<Consumer<?>>> listeners = new HashMap<>();

    private EventBus()
    {}

    public static EventBus getInstance()
    {
        return instance;
    }

    public <T> void subscribe(String eventType, Consumer<Event<T>> listener)
    {
        listeners.computeIfAbsent(eventType, k -> new ArrayList<>()).add(listener);
    }

    @SuppressWarnings("unchecked")
    public <T> void publish(Event<T> event)
    {
        List<Consumer<?>> list = listeners.get(event.getType());
        if(list != null)
        {
            for(Consumer<?> consumer : list)
            {
                ((Consumer<Event<T>>) consumer).accept(event);
            }
        }
    }

    public void clear(String eventType) {
        listeners.remove(eventType);
    }
}
