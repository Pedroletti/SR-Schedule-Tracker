package utils;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * A timer class to ran as a background thread to ensure the program is updated every hour.
 */
public class TimerClock {
    private final ScheduledExecutorService scheduler;
    private final Runnable listener;

    public TimerClock(Runnable listener) {
        this.scheduler = Executors.newSingleThreadScheduledExecutor();
        this.listener = listener;
    }

    /**
     * Starts the clock.
     */
    public void startClock() {
        scheduler.scheduleAtFixedRate(
                this::update,
                1,
                1,
                TimeUnit.HOURS
        );
    }

    /**
     * Runs the update every hour.
     */
    private void update(){
        listener.run();
    }

}
