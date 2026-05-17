package seng201.team0.models;

import java.util.ArrayList;

public class Event {
    private final ArrayList<EventChoice> choices;
    private final String eventDescription;

    public Event(String description, ArrayList<EventChoice> choices){
        this.eventDescription = description;
        this.choices = choices;
    }

    public void choose(int i, Faction faction){
        choices.get(i).doChoice(faction);
    }

    public ArrayList<EventChoice> getChoices(){ return choices; }

    public String getEventDescription(){ return eventDescription;}
}
