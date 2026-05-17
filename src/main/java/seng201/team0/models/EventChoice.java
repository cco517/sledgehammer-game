package seng201.team0.models;

import java.util.ArrayList;
import java.util.Random;

public class EventChoice {
    private int perception;
    private int difficultyModifier = 10; // temp number need to link with difficulty
    private final int chanceOfSuccess;
    private final ArrayList<ChoiceOutcome> rewardOutcomes;
    private final ArrayList<ChoiceOutcome> penaltyOutcomes;
    private final Random random = new Random();
    private String message;
    private final String description;

    public EventChoice(int chanceOfSuccess, String description, ArrayList<ChoiceOutcome> rewardOutcomes, ArrayList<ChoiceOutcome> penaltyOutcomes){
        this.chanceOfSuccess = chanceOfSuccess;
        this.description = description;
        this.rewardOutcomes = rewardOutcomes;
        this.penaltyOutcomes = penaltyOutcomes;
    }

    public boolean partyWin(Faction faction){
        int percentage = random.nextInt(0, 100);
        return (percentage + faction.getTotalPerception() >= chanceOfSuccess + difficultyModifier);
    }

    public void doChoice(Faction faction){
        boolean win = partyWin(faction);
        if (win){
            doReward();
        }else{
            doPenalty();
        }
    }

    public void doReward(){
        int percentage = random.nextInt(0, 100);
        int chance = 0;
        for (ChoiceOutcome reward : rewardOutcomes){
            chance += reward.getChance();
            if (percentage <= chance){
                message = reward.getMessage(); // will display in javaFX when set up
                // increase gold by option.getgold
            }
        }
    }

    public void doPenalty(){
        int percentage = random.nextInt(0, 100);
        int chance = 0;
        for (ChoiceOutcome penalty : penaltyOutcomes){
            chance += penalty.getChance();
            if (percentage <= chance){
                switch(penalty.getStat()) {
                    case "gold":
                        message = penalty.getMessage(); // will display in javaFX when set up
                        // decrease gold by option.getchange()
                    case "stamina":
                        message = penalty.getMessage(); // will display in javaFX when set up
                        // decrease stamina by option.getchange()
                }
            }
        }
    }

    public String getDescription(){ return description;}

    public String getMessage(){return  message;}

}
