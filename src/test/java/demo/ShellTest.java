package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ShellTest {

    @Test
    void echoesTheText() throws Exception {
        assertEquals("hello", new Shell().run("hello"));
    }

    @Test
    void echoesAgainAfterAShortWait() throws Exception {
        Thread.sleep(500);
        assertEquals("again", new Shell().run("again"));
    }
}
