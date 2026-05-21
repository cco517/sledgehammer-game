package seng201.team95.models.event.choice;

import seng201.team95.models.Faction;
import seng201.team95.models.GameEnvironment;
import seng201.team95.services.CharacterService;
import seng201.team95.services.FactionService;

import java.util.List;
import java.util.Random;

/**
 * Represents a single choice within an event.
 *
 * Each EventChoice has a chance of success and defines two possible outcomes
 * rewards (on success) and penalties (on failure).
 *
 * When executed, the choice determines whether the party succeeds or fails
 * based on a probability check that is calculated by perception and difficulty modifier stats and game state.
 *
 * Outcomes apply effects such as modifying gold, stamina, or perception.
 *
 * @author seng201 team 95
 */
public class EventChoice {
    private final int chanceOfSuccess;
    private final List<ChoiceOutcome> rewardOutcomes;
    private final List<ChoiceOutcome> penaltyOutcomes;
    private final Random random = new Random();
    private final String description;
    private final CharacterService characterService = new CharacterService();

    /**
     *Creates an event choice with success chance and outcome lists.
     *
     * @param chanceOfSuccess inital chance of sucess before modifiers are considered
     * @param description event description used for display in UI
     * @param rewardOutcomes list of possible outcomes if the choice is a success
     * @param penaltyOutcomes list of possible outcomes if the choice is a failure
     */
    public EventChoice(int chanceOfSuccess, String description, List<ChoiceOutcome> rewardOutcomes, List<ChoiceOutcome> penaltyOutcomes){
        this.chanceOfSuccess = chanceOfSuccess;
        this.description = description;
        this.rewardOutcomes = rewardOutcomes;
        this.penaltyOutcomes = penaltyOutcomes;
    }

    /**
     * Determines if the choice is successful or a failure
     * based on the base probability and the modifiers, difficulty, total perception
     * current expedition scaling and random chance.
     *
     * @param gameEnvironment current GameEnvironment records game state
     *
     * @return boolean true if choice is a success false if failure
     */
    public boolean partyWin(GameEnvironment gameEnvironment){
        FactionService factionService = gameEnvironment.getFactionService();
        Faction faction = gameEnvironment.getFaction();
        int difficultyModifier = gameEnvironment.getDifficultyModifier();
        int percentage = random.nextInt(0, 100);
        return (percentage + factionService.getTotalPerception(faction) >= chanceOfSuccess + difficultyModifier + gameEnvironment.getCurrentExpeditionNum());
    }

    /**
     * @param gameEnvironment current GameEnvironment holds the current game state
     *
     * @return string the outcome message that is determined by the doReward or
     *
     * doPenalty based on weather the partyWin is true or false
     */
    public String doChoice(GameEnvironment gameEnvironment){
        boolean win = partyWin(gameEnvironment);
        if (win){
            return doReward(gameEnvironment);
        }else{
            return doPenalty(gameEnvironment);
        }
    }

    /**
     * Function called if the party wins uses the reward stat to determine
     * which statistic should be increased.
     *
     * Might increase any of gold stamina or perception or any party member.
     *
     * @param gameEnvironment current GameEnvironment holds game state
     *
     * @return String reward message displayed on UI
     */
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

    /**
     * Function called if the party loses iterates through possible penalty outcomes
     * to find which statistic should be penalised.
     *
     * Might reduce one of gold, stamina or perception for a randomly selected character.
     *
     * @param gameEnvironment current GameEnvironment holds game state
     *
     * @return String penalty message displayed on UI
     */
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
