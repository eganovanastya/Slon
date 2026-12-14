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
        assertTrue(l.bool());
    }

    @Test
    void ifelseQReturnsEnd() {
        SlonLogic l = new SlonLogic();
        assertEquals(new PhrasesSlon().getEnd(), l.ifelse("\\q"));
    }

    @Test
    void ifelseQStopsBot() {
        SlonLogic l = new SlonLogic();
        l.ifelse("\\q");
        assertFalse(l.bool());
    }

    @Test
    void ifelseHelpReturnsHelp() {
        SlonLogic l = new SlonLogic();
        assertEquals(new PhrasesSlon().getHelp(), l.ifelse("\\help"));
    }

    @Test
    void ifelseDefaultEchoesAndSaysBuyElephant() {
        SlonLogic l = new SlonLogic();
        String result = l.ifelse("Привет");
        assertTrue(result.contains("Привет"));
        assertTrue(result.contains("купи слона"));
    }
}