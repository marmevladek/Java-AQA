
package app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    private final App app = new App();

    @Test
    void shouldReturnGreetingForName() {
        assertEquals("Привет, Влад!", app.greet("Влад"));
    }

    @Test
    void shouldReturnGreetingForEmptyName() {
        assertEquals("Привет, !", app.greet(""));
    }

    @Test
    void shouldThrowExceptionForNullName() {
        assertThrows(IllegalArgumentException.class,
                () -> app.greet(null));
    }
}
