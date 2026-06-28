package sk.stu.fiit.parallelechoes.logic;

import java.util.logging.Logger;

public class FearGenerator {
    private static final Logger logger = Logger.getLogger(FearGenerator.class.getName());
    private Thread thread;
    private volatile boolean running = false;
    private Mark mark;
    private float tickInterval = 2.0f;
    private int fearPerTick = 1;

    public FearGenerator(Mark mark) {
        this.mark = mark;
    }

    public void start() {
        if (running) return;
        running = true;
        thread = new Thread(() -> {
            logger.info("FearGenerator started");
            while (running) {
                try {
                    Thread.sleep((long) (tickInterval * 1000));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
                synchronized (mark) {
                    if (!mark.isHidden()) {
                        mark.takeFear(fearPerTick);
                        logger.fine("Passive fear applied: " + mark.getStability());
                    }
                }
            }
            logger.info("FearGenerator stopped");
        });
        thread.setDaemon(true);
        thread.start();
    }

    public void stop() {
        running = false;
        if (thread != null) {
            thread.interrupt();
        }
    }

    public void setInterval(float seconds) {
        this.tickInterval = seconds;
    }
}
