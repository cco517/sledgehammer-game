package seng201.team0.models;

import seng201.team0.services.FactionService;

import java.util.Random;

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

    public Expedition(Area area, GameEnvironment gameEnvironment) {
        this.area = area;
        this.gameEnvironment = gameEnvironment;
        faction = gameEnvironment.getFaction();
        totalNumOfEvents = random.nextInt(5, 8);
        currentEvent = eventCreator.createEvent(area);
    }

    public Boolean nextEvent() {
        System.out.println("Event: " + currentNumOfEvent + " / " + totalNumOfEvents);
        if (!factionService.isPartyAlive(faction)) {
            //end game
            return false;
        }
        currentNumOfEvent ++;
        if (currentNumOfEvent > totalNumOfEvents) {
            currentEvent = eventCreator.createEvent(area);
            return true;
        }else{
            gameEnvironment.endExpedition();
            return false;
        }
    }

    public void startEvent() {
        // UI layer should handle rendering this
        // (kept here as placeholder for now)

        if (currentEvent == null) return;

        // display description with:
        // currentEvent.getEventDescription()

        // display choices with:
        // currentEvent.getChoices()
    }

    public int getTotalNumOfEvents(){return totalNumOfEvents; }

    public int getCurrentNumOfEvent(){return currentNumOfEvent; }

    public Event getCurrentEvent(){ return currentEvent; }
}