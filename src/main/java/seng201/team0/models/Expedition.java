package seng201.team0.models;

import java.util.Random;

public class Expedition {
    private final Random random = new Random();
    private Area area;
    private GameEnvironment gameEnvironment;
    private EventCreator eventCreator = new EventCreator();
    private Event currentEvent;

    public Expedition(Area area, GameEnvironment gameEnvironment){
        this.area = area;
        this.gameEnvironment = gameEnvironment;
    }

    public void doExpedition(){
        gameEnvironment.getFaction().resetNumberOfExpeditions();
        int numOfEvents = random.nextInt(5,7);
        for (int i = 0; i <= numOfEvents; i++){
            if( gameEnvironment.getFaction().isPartyAlive()){
                currentEvent = eventCreator.createEvent(area);
            }else{
                break;
            }
        }
        gameEnvironment.endExpedition();
    }

    public void startEvent(){
        // display description with currentEvent.getEventDescription()
        // display choices with currentEvent.getChoices()
    }
}
