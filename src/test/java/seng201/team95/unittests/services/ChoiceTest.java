package seng201.team95.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team95.models.*;
import seng201.team95.models.character.Character;
import seng201.team95.models.event.Event;
import seng201.team95.models.event.choice.EventChoice;
import seng201.team95.models.event.EventCreator;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class ChoiceTest {
    private final EventCreator eventCreator = new EventCreator();
    private GameEnvironment env = new GameEnvironment(null);
    private List<Character> createCharacters() {
        return List.of(
                new Character("A", 10, 5, 100, 10),
                new Character("B", 10, 5, 100, 10),
                new Character("C", 10, 5, 100, 10)
        );
    }

    private Event shipEvent;
    private Event moonEvent;
    private Event planetEvent;

    @BeforeEach
    void setUpTest() {
        shipEvent = eventCreator.createEvent(Area.SHIP);
        moonEvent = eventCreator.createEvent(Area.MOON);
        planetEvent = eventCreator.createEvent(Area.PLANET);
        env.onSetupComplete("", createCharacters(), Difficulty.EASY, 7);
    }

    @Test
    void doWinIsBoolean(){
        for (EventChoice choice : shipEvent.getChoices()){
            assertInstanceOf(Boolean.class, choice.partyWin(env));
        }
        for (EventChoice choice : moonEvent.getChoices()){
            assertInstanceOf(Boolean.class, choice.partyWin(env));
        }
        for (EventChoice choice : planetEvent.getChoices()){
            assertInstanceOf(Boolean.class, choice.partyWin(env));
        }

    }

    @Test
    void doChoiceString(){
        for (EventChoice choice : moonEvent.getChoices()){
            assertInstanceOf(String.class, choice.doChoice(env));
        }
        for (EventChoice choice : planetEvent.getChoices()){
            assertInstanceOf(String.class, choice.doChoice(env));
        }
        for (EventChoice choice : shipEvent.getChoices()){
            assertInstanceOf(String.class, choice.doChoice(env));
        }
    }

}
