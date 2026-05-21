package seng201.team95.models;

import java.util.List;

public class Event {
    private final List<EventChoice> choices;
    private final String eventDescription;

    public Event(String description, List<EventChoice> choices){
        this.eventDescription = description;
        this.choices = choices;
    }

    public List<EventChoice> getChoices(){ return choices; }

    public String getEventDescription(){ return eventDescription;}
}
