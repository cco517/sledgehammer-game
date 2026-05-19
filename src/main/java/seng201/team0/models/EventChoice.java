package seng201.team0.models;

import seng201.team0.services.CharacterService;
import seng201.team0.services.FactionService;

import java.util.List;
import java.util.Random;

public class EventChoice {
    private final int chanceOfSuccess;
    private final List<ChoiceOutcome> rewardOutcomes;
    private final List<ChoiceOutcome> penaltyOutcomes;
    private final Random random = new Random();
    private String message;
    private final String description;
    private final CharacterService characterService = new CharacterService();

    public EventChoice(int chanceOfSuccess, String description, List<ChoiceOutcome> rewardOutcomes, List<ChoiceOutcome> penaltyOutcomes){
        this.chanceOfSuccess = chanceOfSuccess;
        this.description = description;
        this.rewardOutcomes = rewardOutcomes;
        this.penaltyOutcomes = penaltyOutcomes;
    }

    public boolean partyWin(GameEnvironment gameEnvironment){
        FactionService factionService = gameEnvironment.getFactionService();
        Faction faction = gameEnvironment.getFaction();
        int difficultyModifier = gameEnvironment.getDifficultyModifier();
        int percentage = random.nextInt(0, 100);
        return (percentage + factionService.getTotalPerception(faction) >= chanceOfSuccess + difficultyModifier);
    }

    public void doChoice(GameEnvironment gameEnvironment){
        boolean win = partyWin(gameEnvironment);
        if (win){
            doReward(gameEnvironment);
        }else{
            doPenalty(gameEnvironment);
        }
    }

    public void doReward(GameEnvironment gameEnvironment){
        int percentage = random.nextInt(0, 100);
        int chance = 0;
        for (ChoiceOutcome reward : rewardOutcomes){
            chance += reward.getChance();
            if (percentage <= chance){
                message = reward.getMessage(); // will display in javaFX when set up
                gameEnvironment.setGold(gameEnvironment.getGold() + reward.getChange());
            }
        }
    }

    public void doPenalty(GameEnvironment gameEnvironment){
        Faction faction = gameEnvironment.getFaction();
        int percentage = random.nextInt(0, 100);
        int chance = 0;
        for (ChoiceOutcome penalty : penaltyOutcomes){
            chance += penalty.getChance();
            if (percentage <= chance){
                switch(penalty.getStat()) {
                    case GOLD:
                        message = penalty.getMessage(); // will display in javaFX when set up
                        gameEnvironment.setGold(gameEnvironment.getGold() - penalty.getChange());
                    case STAMINA:
                        message = penalty.getMessage(); // will display in javaFX when set up
                        int i = random.nextInt(0,faction.getParty().size());
                        characterService.decreaseStamina(faction.getParty().get(i), penalty.getChange());
                }
            }
        }
    }

    public String getDescription(){ return description;}

    public String getMessage(){return  message;}

}
