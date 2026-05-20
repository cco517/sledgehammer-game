package seng201.team0.models;

import java.util.List;

public class ChoiceCreator {

    // Regular choices

    public EventChoice runAway(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Run Away", List.of(new ChoiceOutcome("You successfully escape", 70,Stat.GOLD, 0),
                                                                                new ChoiceOutcome("You escaped and stole 15 gold!", 30,Stat.GOLD, 15)),
                                                                        List.of(new ChoiceOutcome("You escape and lose stamina from exhaustion", 60,Stat.STAMINA, 5),
                                                                                new ChoiceOutcome("You escape and drop gold in your haste", 40,Stat.GOLD, 8)));
    }

    public EventChoice fightEasy(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Fight", List.of(new ChoiceOutcome("You Defeat them and take their gold", 70,Stat.GOLD, 15),
                                                                             new ChoiceOutcome("You beat them and take their treasure", 30,Stat.GOLD, 35)),
                                                                     List.of(new ChoiceOutcome("You lose the fight and flee", 50,Stat.STAMINA, 5),
                                                                             new ChoiceOutcome("You're beaten and barely escape", 20,Stat.STAMINA, 15),
                                                                             new ChoiceOutcome("They beat you and take your gold", 30,Stat.GOLD, 15)));
    }

    public EventChoice bribe(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Bribe", List.of(new ChoiceOutcome("They pity you and give you 5 gold", 100,Stat.GOLD, 5)),
                                                                    List.of(new ChoiceOutcome("They happily accept your offer", 50,Stat.GOLD, 10),
                                                                             new ChoiceOutcome("They accept your offer at a high price", 30,Stat.GOLD, 20),
                                                                             new ChoiceOutcome("They would rather take all your gold, and a fight ensues", 20,Stat.STAMINA, 7)));
    }

    public EventChoice reason(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Try reason", List.of(new ChoiceOutcome("You're so convincing they give you gold", 30,Stat.GOLD, 25),
                                                                                new ChoiceOutcome("They agree to a truce and you both move on", 70,Stat.GOLD, 0)),
                                                                        List.of(new ChoiceOutcome("They would rather speak with actions then words and attack", 70,Stat.STAMINA, 8),
                                                                                new ChoiceOutcome("They punch your adventurer in the face and continue", 30,Stat.STAMINA, 2)));
    }

    // Ship choices

    public EventChoice fixYourself(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Fix it yourself", List.of(new ChoiceOutcome("good as new, your adventures will go further now", 20,Stat.PERCEPTION , 1),
                                                                                     new ChoiceOutcome("You find a piece of gold blocking the core", 20,Stat.GOLD , 10)),
                                                                             List.of(new ChoiceOutcome("You're no engineer, it blew up in your face", 20,Stat.PERCEPTION, 1),
                                                                                     new ChoiceOutcome("You just make it worse and buy a new one", 20,Stat.GOLD, 20)));
    }

    public EventChoice buyNew(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Buy a new one", List.of(new ChoiceOutcome("The merchant owes you a favour, you get it for free", 100,Stat.GOLD, 0)),
                                                                             List.of(new ChoiceOutcome("You purchase a cheap secondhand HyperDrive", 80,Stat.GOLD, 5),
                                                                                     new ChoiceOutcome("You buy the newest top of the line WarHyper40K", 20,Stat.GOLD, 30)));
    }

    public EventChoice findDrive(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Search for a new one", List.of(new ChoiceOutcome("One just appears out the blue", 30,Stat.GOLD, 20),
                                                                                          new ChoiceOutcome("You don't find a hyper drive, but there's lots of gold", 70,Stat.GOLD, 10)),
                                                                                  List.of(new ChoiceOutcome("You spend all day searching and find nothing", 50,Stat.STAMINA, 5),
                                                                                          new ChoiceOutcome("You don't find a hyper drive and lose your wallet", 50,Stat.GOLD, 10)));
    }

    public EventChoice ignoreDrive(int chanceOfSuccess) {
        return new EventChoice(chanceOfSuccess, "Ignore it", List.of(new ChoiceOutcome("You ignore it and the problem goes away", 30,Stat.GOLD, 20)),
                                                                       List.of(new ChoiceOutcome("The problem gets worse and you have to replace it", 50,Stat.GOLD, 20),
                                                                               new ChoiceOutcome("You try going hyperspeed and it blows up", 50,Stat.STAMINA, 7)));
    }
}
