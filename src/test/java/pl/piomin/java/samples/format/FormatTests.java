package pl.piomin.java.samples.format;

import org.junit.jupiter.api.Test;

import java.util.HexFormat;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class FormatTests {

    @Test
    void hex() {
        HexFormat format = HexFormat.of();

        byte[] input = new byte[] {127, 0, -50, 105};
        String hex = format.formatHex(input);
        System.out.println(hex);

        byte[] output = format.parseHex(hex);
        assertArrayEquals(input, output);
    }
}
