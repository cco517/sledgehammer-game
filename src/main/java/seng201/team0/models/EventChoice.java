package seng201.team0.models;

import java.util.ArrayList;
import java.util.Random;

public class EventChoice {
    private int perception = 5; // temp number need to link with perception
    private int difficultyModifier = 10; // temp number need to link with difficulty
    private final int chanceOfSuccess;
    private final ArrayList<ChoiceOption> rewardOptions;
    private final ArrayList<ChoiceOption> penaltyOptions;
    private final Random random = new Random();
    private String message;
    private final String description;

    public EventChoice(int chanceOfSuccess, String description, ArrayList<ChoiceOption> rewardOptions, ArrayList<ChoiceOption> penaltyOptions){
        this.chanceOfSuccess = chanceOfSuccess;
        this.description = description;
        this.rewardOptions = rewardOptions;
        this.penaltyOptions = penaltyOptions;
    }

    public boolean partyWin(){
        int percentage = random.nextInt(0, 100);
        if (percentage + perception >= chanceOfSuccess + difficultyModifier){
            return true;
        }
        return false;
    }

    public void doChoice(){
        boolean win = partyWin();
        if (win){
            doReward();
        }else{
            doPenalty();
        }
    }

    public void doReward(){
        int percentage = random.nextInt(0, 100);
        int chance = 0;
        for (ChoiceOption reward : rewardOptions){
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
        for (ChoiceOption penalty : penaltyOptions){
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
