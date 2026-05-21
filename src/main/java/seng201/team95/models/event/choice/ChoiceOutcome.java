package seng201.team95.models.event.choice;

import seng201.team95.models.Stat;

/**
 * Public record to record the fields of a choice outcome
 * @param message the message attached to a ChoiceOutcome
 * @param chance chance of the ChoiceOutcome out of 100
 * @param stat the stat type that will change
 * @param change the amount the stat changes by
 *
 * @author seng201 team 95
 */
public record ChoiceOutcome(String message, int chance, Stat stat, int change) {

}
