package pl.piomin.java.samples.collections;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.SequencedCollection;
import java.util.SequencedSet;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SequencedCollectionTests {

    @Test
    void shouldCallSet() {
        SequencedSet<Integer> s = new LinkedHashSet<>();
        s.add(0);
        s.add(9);
        System.out.println(s);
        assertEquals(0, s.getFirst());
        assertEquals(9, s.getLast());
        s.addFirst(5);
        s.addLast(10);
        System.out.println(s);
        assertEquals(5, s.getFirst());
        assertEquals(10, s.getLast());
        s.removeFirst();
        s.removeLast();
        assertEquals(0, s.getFirst());
        assertEquals(9, s.getLast());
        s = s.reversed();
        System.out.println(s);
        assertEquals(9, s.getFirst());
        assertEquals(0, s.getLast());
    }

    @Test
    void shouldCallList() {
        SequencedCollection<Integer> s = new ArrayList<>();
        s.add(0);
        s.add(9);
        System.out.println(s);
        assertEquals(0, s.getFirst());
        assertEquals(9, s.getLast());
        s.addFirst(5);
        s.addLast(10);
        System.out.println(s);
        assertEquals(5, s.getFirst());
        assertEquals(10, s.getLast());
        s.removeFirst();
        s.removeLast();
        assertEquals(0, s.getFirst());
        assertEquals(9, s.getLast());
        s = s.reversed();
        System.out.println(s);
        assertEquals(9, s.getFirst());
        assertEquals(0, s.getLast());
    }
}
