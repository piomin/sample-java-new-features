package pl.piomin.java.samples.optional;

import org.junit.jupiter.api.Test;
import pl.piomin.java.samples.records.Person;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OptionalMethodsTests {

    private final OptionalMethods methods = new OptionalMethods();

    @Test
    void shouldGetPersonById() {
        Person expected = new Person("TestName", 30);

        assertEquals(expected, methods.getPersonById(1L));
        assertEquals(expected, methods.getPersonByIdOldWay(1L));
    }

}
