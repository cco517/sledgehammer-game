package seng201.team0.models;

import java.util.ArrayList;

public class Event {
    private final ArrayList<EventChoice> choices;
    private final String eventDescription;

    public Event(String description, ArrayList<EventChoice> choices){
        this.eventDescription = description;
        this.choices = choices;
    }

    public void choose(int i){
        choices.get(i).doChoice();
    }

    public String getEventDescription(){ return eventDescription;}
}
