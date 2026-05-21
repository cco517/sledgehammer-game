package seng201.team95.models;

import seng201.team95.services.CharacterService;
import seng201.team95.services.FactionService;

import java.util.List;
import java.util.Random;

public class EventChoice {
    private final int chanceOfSuccess;
    private final List<ChoiceOutcome> rewardOutcomes;
    private final List<ChoiceOutcome> penaltyOutcomes;
    private final Random random = new Random();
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
        return (percentage + factionService.getTotalPerception(faction) >= chanceOfSuccess + difficultyModifier + gameEnvironment.getCurrentExpeditionNum());
    }

    public String doChoice(GameEnvironment gameEnvironment){
        boolean win = partyWin(gameEnvironment);
        if (win){
            return doReward(gameEnvironment);
        }else{
            return doPenalty(gameEnvironment);
        }
    }

    public String doReward(GameEnvironment gameEnvironment){
        Faction faction = gameEnvironment.getFaction();
        int percentage = random.nextInt(0, 100);
        int chance = 0;
        for (ChoiceOutcome reward : rewardOutcomes){
            chance += reward.chance();
            if (percentage <= chance){
                switch(reward.stat()) {
                    case GOLD:
                        gameEnvironment.setGold(gameEnvironment.getGold() + reward.change());
                        return reward.message();
                    case STAMINA:
                        int i = random.nextInt(0, faction.getParty().size());
                        characterService.increaseStamina(faction.getParty().get(i), reward.change());
                        return reward.message();
                    case PERCEPTION:
                        int j = random.nextInt(0, faction.getParty().size());
                        characterService.increasePerception(faction.getParty().get(j), reward.change());
                        return reward.message();
                    default:
                        return "";
                }
            }
        }
        return "";
    }

    public String doPenalty(GameEnvironment gameEnvironment){
        Faction faction = gameEnvironment.getFaction();
        int percentage = random.nextInt(0, 100);
        int chance = 0;
        for (ChoiceOutcome penalty : penaltyOutcomes){
            chance += penalty.chance();
            if (percentage <= chance){
                switch(penalty.stat()) {
                    case GOLD:
                        gameEnvironment.setGold(gameEnvironment.getGold() - penalty.change());
                        return penalty.message();
                    case STAMINA:
                        int i = random.nextInt(0,faction.getParty().size());
                        characterService.decreaseStamina(faction.getParty().get(i), penalty.change());
                        return penalty.message();
                    case PERCEPTION:
                        int j = random.nextInt(0, faction.getParty().size());
                        characterService.increasePerception(faction.getParty().get(j), penalty.change());
                        return penalty.message();
                    default:
                        return "";
                }
            }
        }
        return "";
    }

    public String getDescription(){ return description;}


}
