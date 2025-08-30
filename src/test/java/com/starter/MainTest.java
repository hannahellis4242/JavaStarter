package com.starter;

import org.junit.jupiter.api.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class MainTest {

    @Test
    void hamcrestExample() {
        String message = "Hello, Starter App!";
        assertThat(message, startsWith("Hello"));
        assertThat(message, containsString("Starter"));
        assertThat(message.length(), greaterThan(10));
    }
}
