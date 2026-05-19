package seng201.team0.models;

import java.util.List;

public class ChoiceCreator {

    // Regular choices

    public EventChoice runAway(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Run Away", List.of(new ChoiceOutcome("You successfully escape", 90, 0),
                                                                                new ChoiceOutcome("You escaped and stole 15 gold!", 10, 15)),
                                                                        List.of(new ChoiceOutcome("You escape and lose stamina from exhaustion", 80,Stat.STAMINA, 5),
                                                                                new ChoiceOutcome("You escape and drop gold in your haste", 20,Stat.GOLD, 8)));
    }

    public EventChoice fightEasy(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Fight", List.of(new ChoiceOutcome("You Defeat them and take their gold", 70, 10),
                                                                             new ChoiceOutcome("You beat them and take their treasure", 30, 20)),
                                                                     List.of(new ChoiceOutcome("You lose the fight and flee", 70,Stat.STAMINA, 5),
                                                                             new ChoiceOutcome("You're beaten and barely escape", 20,Stat.STAMINA, 15),
                                                                             new ChoiceOutcome("They beat you and take your gold", 10,Stat.GOLD, 15)));
    }

    public EventChoice bribe(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Bribe", List.of(new ChoiceOutcome("They pity you and give you 5 gold", 100, 5)),
                                                                    List.of(new ChoiceOutcome("They happily accept your offer", 60,Stat.GOLD, 10),
                                                                             new ChoiceOutcome("They accept your offer at a high price", 30,Stat.GOLD, 20),
                                                                             new ChoiceOutcome("They would rather take all your gold, and a fight ensues", 10,Stat.STAMINA, 7)));
    }

    public EventChoice reason(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Try reason", List.of(new ChoiceOutcome("You're so convincing they agree to give you their golden pocket watch as a token of friendship", 20, 25),
                                                                                new ChoiceOutcome("They agree to a truce and you both move on", 70, 0)),
                                                                        List.of(new ChoiceOutcome("They would rather speak with actions then words and attack", 80,Stat.STAMINA, 8),
                                                                                new ChoiceOutcome("They punch your adventurer in the face and continue", 20,Stat.STAMINA, 2)));
    }

    // Ship choices

    public EventChoice fixHyperDrive(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Fix it yourself", List.of(new ChoiceOutcome("You're so convincing they agree to give you their golden pocket watch as a token of friendship", 20, 25),
                                                                                     new ChoiceOutcome("They agree to a truce and you both move on", 70, 0)),
                                                                             List.of(new ChoiceOutcome("They would rather speak with actions then words and attack", 80,Stat.STAMINA, 8),
                                                                                     new ChoiceOutcome("They punch your adventurer in the face and continue", 20,Stat.STAMINA, 2)));
    }
}
