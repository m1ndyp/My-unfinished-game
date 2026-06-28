package sk.stu.fiit.parallelechoes;

import org.junit.Before;
import org.junit.Test;
import sk.stu.fiit.parallelechoes.logic.*;

import static org.junit.Assert.*;

public class EventBusTest {

    @Before
    public void setUp() {
        EventBus.getInstance().clear("test.event");
        EventBus.getInstance().clear("other.event");
    }

    // ========== 1. SINGLETON ==========

    @Test
    public void testSingletonIsSameInstance() {
        assertSame(EventBus.getInstance(), EventBus.getInstance());
    }

    // ========== 2. SUBSCRIBE / PUBLISH ==========

    @Test
    public void testSubscribeAndPublish() {
        int[] received = {0};
        EventBus.getInstance().subscribe("test.event",
            (Event<Integer> e) -> received[0] = e.getData());

        EventBus.getInstance().publish(new Event<>("test.event", 42));
        assertEquals(42, received[0]);
    }

    @Test
    public void testPublishWithNoSubscriberDoesNotCrash() {
        // должен не крашнуться
        EventBus.getInstance().publish(new Event<>("no.subscribers", "data"));
    }

    @Test
    public void testMultipleSubscribersAllReceive() {
        int[] a = {0}, b = {0};
        EventBus.getInstance().subscribe("test.event",
            (Event<Integer> e) -> a[0] = e.getData());
        EventBus.getInstance().subscribe("test.event",
            (Event<Integer> e) -> b[0] = e.getData());

        EventBus.getInstance().publish(new Event<>("test.event", 7));
        assertEquals(7, a[0]);
        assertEquals(7, b[0]);
    }

    @Test
    public void testClearRemovesSubscribers() {
        int[] count = {0};
        EventBus.getInstance().subscribe("test.event",
            (Event<String> e) -> count[0]++);

        EventBus.getInstance().clear("test.event");
        EventBus.getInstance().publish(new Event<>("test.event", "x"));
        assertEquals(0, count[0]);
    }

    @Test
    public void testDifferentEventTypesAreIsolated() {
        int[] received = {0};
        EventBus.getInstance().subscribe("other.event",
            (Event<Integer> e) -> received[0] = e.getData());

        EventBus.getInstance().publish(new Event<>("test.event", 99));
        assertEquals(0, received[0]);
    }
}
