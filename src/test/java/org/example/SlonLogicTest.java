package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SlonLogicTest {

    @Test
    void startReturnsGreetingNotHelp() {
        SlonLogic l = new SlonLogic();
        PhrasesSlon p = new PhrasesSlon();
        assertEquals(p.getGreeting(), l.start());
        assertNotEquals(p.getHelp(), l.start());
    }

    @Test
    void flagIsTrueByDefault() {
        SlonLogic l = new SlonLogic();
        assertTrue(l.isRunning());
    }

    @Test
    void ifelseQReturnsEnd() {
        SlonLogic l = new SlonLogic();
        assertEquals(new PhrasesSlon().getEnd(), l.respond("\\q"));
    }

    @Test
    void ifelseQStopsBot() {
        SlonLogic l = new SlonLogic();
        l.respond("\\q");
        assertFalse(l.isRunning());
    }

    @Test
    void ifelseHelpReturnsHelp() {
        SlonLogic l = new SlonLogic();
        assertEquals(new PhrasesSlon().getHelp(), l.respond("\\help"));
    }

    @Test
    void ifelseDefaultEchoesAndSaysBuyElephant() {
        SlonLogic l = new SlonLogic();
        String result = l.respond("Привет");
        assertTrue(result.contains("Привет"));
        assertTrue(result.contains("купи слона"));
    }
}