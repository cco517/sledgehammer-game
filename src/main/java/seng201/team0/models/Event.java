package seng201.team0.models;

import java.util.List;

public class Event {
    private final List<EventChoice> choices;
    private final String eventDescription;

    public Event(String description, List<EventChoice> choices){
        this.eventDescription = description;
        this.choices = choices;
    }

    public void choose(int i, GameEnvironment gameEnvironment){
        choices.get(i).doChoice(gameEnvironment);
    }

    public List<EventChoice> getChoices(){ return choices; }

    public String getEventDescription(){ return eventDescription;}
}
