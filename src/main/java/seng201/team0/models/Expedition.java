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
    int currentNumOfEvent = 0;

    public Expedition(Area area, GameEnvironment gameEnvironment) {
        this.area = area;
        this.gameEnvironment = gameEnvironment;
        faction = gameEnvironment.getFaction();
        totalNumOfEvents = random.nextInt(5, 8);
        currentEvent = eventCreator.createEvent(area);
    }

    public Boolean nextEvent() {
        if (!factionService.isPartyAlive(faction)) {
            gameEnvironment.onExpeditionScreenComplete();
            return false;
        }
        else {
            currentNumOfEvent++;

            System.out.println("Event: " + currentNumOfEvent + " / " + totalNumOfEvents);

            if (currentNumOfEvent < totalNumOfEvents) {
                currentEvent = eventCreator.createEvent(area);
                System.out.println("True");
                return true;

            } else {
                System.out.println("done");
                return false;
            }
        }
    }

    public int getTotalNumOfEvents(){return totalNumOfEvents; }

    public int getCurrentNumOfEvent(){return currentNumOfEvent; }

    public Event getCurrentEvent(){ return currentEvent; }
}