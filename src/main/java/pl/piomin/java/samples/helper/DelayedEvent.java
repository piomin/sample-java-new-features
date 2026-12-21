package pl.piomin.java.samples.helper;

import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

public record DelayedEvent(long startTime, String msg) implements Delayed {

    @Override
    public long getDelay(TimeUnit unit) {
        long diff = startTime - System.currentTimeMillis();
        return unit.convert(diff, TimeUnit.MILLISECONDS);
    }

    @Override
    public int compareTo(Delayed o) {
        return Long.compare(this.startTime, ((DelayedEvent) o).startTime);
    }

}
