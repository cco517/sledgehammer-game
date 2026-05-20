package seng201.team0.models;

import java.util.List;
import java.util.Random;

public class EventCreator {
    private final Random random = new Random();
    private final ChoiceCreator choiceCreator = new ChoiceCreator();

    protected final List<String> regularEvents = List.of("Pirates", "Aliens");
    protected final List<String> moonEvents = List.of("");
    protected final List<String> planetEvents = List.of("");
    protected final List<String> shipEvents = List.of("Hyperdrive");

    public Event createEvent(Area area){
        int chanceOfSpecialEvent = random.nextInt(0,3);
        if(chanceOfSpecialEvent != 0){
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
            case "Pirates":
                return new Event("You are attacked by a band of Space Pirates", List.of(choiceCreator.runAway(50),
                                                                                                  choiceCreator.fightEasy(60),
                                                                                                  choiceCreator.bribe(10),
                                                                                                  choiceCreator.reason(10)));
            case "Aliens":
                return new Event("You're attacked by a group of Aliens", List.of(choiceCreator.runAway(80),
                                                                                           choiceCreator.fightEasy(50),
                                                                                           choiceCreator.bribe(2),
                                                                                           choiceCreator.reason(20)));
            case "HyperDrive":
                return new Event("Your Hyperdrive breaks down", List.of(choiceCreator.runAway(50),
                                                                                  choiceCreator.fightEasy(60),
                                                                                  choiceCreator.bribe(10),
                                                                                  choiceCreator.reason(10)));
            default:
                return new Event("", null);
        }
    }
}
