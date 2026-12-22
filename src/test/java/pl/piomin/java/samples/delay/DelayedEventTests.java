package pl.piomin.java.samples.delay;

import org.junit.jupiter.api.Test;
import pl.piomin.java.samples.helper.DelayedEvent;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DelayedEventTests {

    @Test
    void shouldOrderEventsFarApart() {
        DelayedEvent earlier = new DelayedEvent(0, "earlier");
        DelayedEvent later = new DelayedEvent(Duration.ofDays(30).toMillis(), "later");

        assertTrue(earlier.compareTo(later) < 0);
        assertTrue(later.compareTo(earlier) > 0);
    }

}
