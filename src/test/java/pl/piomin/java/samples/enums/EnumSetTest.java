package pl.piomin.java.samples.enums;

import org.junit.jupiter.api.Test;
import pl.piomin.java.samples.helper.ColorOfRainbow;

import java.util.EnumSet;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EnumSetTest {

    @Test
    void test() {
        EnumSet<ColorOfRainbow> part = EnumSet.range(ColorOfRainbow.ORANGE, ColorOfRainbow.BLUE);
        part.removeIf(c -> c.name().length() > 5);
        System.out.println(part);
        assertEquals(2, part.size());
        EnumSet<ColorOfRainbow> c = EnumSet.complementOf(part);
        System.out.println(c);
    }

}
