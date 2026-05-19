package seng201.team0.models;

import java.util.List;
import java.util.Random;

public class EventCreator {
    private final Random random = new Random();
    private final ChoiceCreator choiceCreator = new ChoiceCreator();

    protected final List<String> regularEvents = List.of("pirates");
    protected final List<String> moonEvents = List.of("");
    protected final List<String> planetEvents = List.of("");
    protected final List<String> shipEvents = List.of("");

    public Event createEvent(Area area){
        int chanceOfSpecialEvent = random.nextInt(1,3);
        if(chanceOfSpecialEvent != 1){
            return findEvent(regularEvents.get(random.nextInt(0,regularEvents.size())));
        }else{
            return switch (area) {
                case MOON -> findEvent(moonEvents.get(random.nextInt(0, moonEvents.size())));
                case PLANET -> findEvent(planetEvents.get(random.nextInt(0, planetEvents.size())));
                case SHIP -> findEvent(shipEvents.get(random.nextInt(0, shipEvents.size())));
                default -> findEvent("");
            };
        }

    }

    public Event findEvent(String name){
        switch (name){
            case "pirates":
                return new Event("You are attacked by a band of Space Pirates", List.of(choiceCreator.runAway(50),
                                                                                                  choiceCreator.fightEasy(60),
                                                                                                  choiceCreator.bribe(10),
                                                                                                  choiceCreator.reason(10)));
            default:
                return new Event("", null);
        }
    }
}
