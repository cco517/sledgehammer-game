package seng201.team95.models;

import seng201.team95.models.event.Event;
import seng201.team95.models.event.EventCreator;
import seng201.team95.services.FactionService;

import java.util.Random;

/**
 * Expedition class is responsible for controlling the events selected.
 *
 * Sets the next event after checking conditions for ending the expedition.
 * If not valid adventurers left or event number is equal to total events.
 *
 * @author seng201 team 95
 */
public class Expedition {

    private final Random random = new Random();
    private final Area area;
    private final GameEnvironment gameEnvironment;
    private final EventCreator eventCreator = new EventCreator();
    private Event currentEvent;
    private Faction faction;
    FactionService factionService = new FactionService();
    int totalNumOfEvents;
    int currentNumOfEvent = 1;

    /**
     * Constructs the expedition including number of events and initialises randoms.
     * Sets the area so that area specific events are included.
     *
     * @param area the selected area that determines unique events
     * @param gameEnvironment current GameEnvironment holds the game state
     */
    public Expedition(Area area, GameEnvironment gameEnvironment) {
        this.area = area;
        this.gameEnvironment = gameEnvironment;
        faction = gameEnvironment.getFaction();
        totalNumOfEvents = random.nextInt(5, 8);
        currentEvent = eventCreator.createEvent(area);
    }

    /**
     * Determines weather there should be a next event
     * based on if the party has any remaining adventurers that are alive and if
     * current event is not greater than or equal to total events.
     *
     * @return Boolean true if there is a next event,
     * false if expedition should end and return to faction screen
     */
    public Boolean nextEvent() {
        if (!factionService.isPartyAlive(faction)) {
            gameEnvironment.onExpeditionScreenComplete();
            return false;
        }
        else {
            currentNumOfEvent++;

            if (currentNumOfEvent <= totalNumOfEvents) {
                currentEvent = eventCreator.createEvent(area);
                return true;

            } else {
                return false;
            }
        }
    }

    public Event getCurrentEvent(){ return currentEvent; }

    public int getTotalNumOfEvents(){ return totalNumOfEvents; }

    public int getCurrentNumOfEvent(){ return currentNumOfEvent; }
}