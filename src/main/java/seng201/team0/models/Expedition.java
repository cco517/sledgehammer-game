package seng201.team0.models;

import java.util.ArrayList;
import java.util.Random;

public class Expedition {
    private final Random random = new Random();
    private Area area;
    private ArrayList<Event> events;
    private GameEnvironment gameEnvironment;

    public Expedition(Area area, GameEnvironment gameEnvironment){
        this.area = area;
        this.gameEnvironment = gameEnvironment;
    }

    public void doExpedition(){
        gameEnvironment.getFaction().resetNumberOfExpeditions();
        int numOfEvents = random.nextInt(5,7);
        for (int i = 0; i <= numOfEvents; i++){
            if( gameEnvironment.getFaction().isPartyAlive()){ // implement get stamina
                startEvent();
            }else{
                break;
            }
        }
        gameEnvironment.endExpedition();
    }

    public void startEvent(){
        int i = random.nextInt(0, events.size());
        Event currentEvent = events.get(i);
        // display description with currentEvent.getEventDescription()
        // display choices with currentEvent.getChoices()
    }
}
