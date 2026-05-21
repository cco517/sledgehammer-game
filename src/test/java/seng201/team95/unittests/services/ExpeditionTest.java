package seng201.team95.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team95.models.*;
import seng201.team95.models.character.Character;
import seng201.team95.models.event.Event;
import seng201.team95.models.event.EventCreator;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ExpeditionTest {
    private final EventCreator eventCreator = new EventCreator();
    private GameEnvironment env;
    private List<Character> createCharacters() {
        return List.of(
                new Character("A", 10, 5, 100, 10),
                new Character("B", 10, 5, 100, 10),
                new Character("C", 10, 5, 100, 10)
        );
    }

    private Expedition planetExpedition;
    private Expedition moonExpedition;

    @BeforeEach
    void setUpTest() {
        env = new GameEnvironment(null);
        env.onSetupComplete("Test", createCharacters(), Difficulty.EASY, 5);
        planetExpedition = new Expedition(Area.PLANET, env);
    }

    @Test
    void uniqueEvent() {
        Event moonEvent1 = eventCreator.createEvent(Area.MOON);
        Event moonEvent2 = eventCreator.createEvent(Area.MOON);
        assertNotSame(moonEvent1, moonEvent2);
    }

    @Test
    void newEvent(){
        Event first = planetExpedition.getCurrentEvent();
        planetExpedition.nextEvent();
        Event second = planetExpedition.getCurrentEvent();
        assertNotSame(first, second);
    }

    @Test
    void deadParty(){
        List<Character> deadCharacters = List.of(
                    new Character("A", 0, 5, 100, 10),
                    new Character("B", 0, 5, 100, 10),
                    new Character("C", 0, 5, 100, 10));
        env = new GameEnvironment(null);
        env.onSetupComplete("Test", deadCharacters, Difficulty.EASY, 6);
        moonExpedition = new Expedition(Area.MOON, env);
        assertFalse(moonExpedition.nextEvent());
    }

}
