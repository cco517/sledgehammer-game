package seng201.team0.models;

import seng201.team0.services.FactionService;

import java.util.Random;

public class Expedition {

    private final Random random = new Random();
    private final Area area;
    private final GameEnvironment gameEnvironment;
    private final EventCreator eventCreator = new EventCreator();
    private Event currentEvent;

    public Expedition(Area area, GameEnvironment gameEnvironment) {
        this.area = area;
        this.gameEnvironment = gameEnvironment;
    }

    public void doExpedition() {

        // Cache references (cleaner + faster + easier to read)
        Faction faction = gameEnvironment.getFaction();
        FactionService factionService = gameEnvironment.getFactionService();

        // Reset expedition counters
        factionService.resetNumberOfExpeditions(faction);

        // FIX: correct loop condition (no off-by-one bug)
        int numOfEvents = random.nextInt(5, 7);

        for (int i = 0; i < numOfEvents; i++) {

            // Check if party is still alive
            if (!factionService.isPartyAlive(faction)) {
                break;
            }
            currentEvent = eventCreator.createEvent(area);
            startEvent();
        }

        // End expedition
        gameEnvironment.endExpedition();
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
}