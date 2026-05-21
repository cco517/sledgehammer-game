package seng201.team95.models.event;

import seng201.team95.models.event.choice.EventChoice;

import java.util.List;

/**
 * Represents a single event that occurs during an expedition.
 *
 * An Event contains a description shown to the player and a set of
 * possible choices they can make, each leading to different outcomes.
 *
 * @author seng201 team 95
 */
public class Event {
    private final List<EventChoice> choices;
    private final String eventDescription;

    /**
     * Creates a new Event with a description and available choices.
     *
     * @param description the text shown to the player describing the event
     * @param choices the list of choices the player can select
     */
    public Event(String description, List<EventChoice> choices){
        this.eventDescription = description;
        this.choices = choices;
    }

    public List<EventChoice> getChoices(){ return choices; }

    public String getEventDescription(){ return eventDescription;}
}
