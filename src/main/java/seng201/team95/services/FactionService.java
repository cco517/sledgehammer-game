package seng201.team95.services;

import seng201.team95.exceptions.FactionException;
import seng201.team95.models.Character;
import seng201.team95.models.GameEnvironment;
import seng201.team95.models.Item;
import seng201.team95.models.Faction;

import java.util.ArrayList;
import java.util.Random;

public class FactionService {

    CharacterService characterService = new CharacterService();
    private final Random random = new Random();

    public void swap(Faction faction, Character selected, Character swapped) throws FactionException {

        boolean selectedInParty = faction.getParty().contains(selected);
        boolean swappedInParty = swapped != null && faction.getParty().contains(swapped);

        if (swapped == null) {
            if (selectedInParty && faction.getParty().size() > 1) {
                partyToReserves(faction, selected);
            } else {
                reservesToParty(faction, selected);
            }
            return;
        }

        if (selectedInParty) {
            if (swappedInParty){
                return;
            }
            if(faction.getParty().size() == 1){
                reservesToParty(faction, swapped);
                partyToReserves(faction, selected);
            }else{
                faction.getReserves().remove(swapped);
                partyToReserves(faction, selected);
                faction.getParty().add(swapped);
            }
        } else {
            if (!swappedInParty){
                return;
            }
            if(faction.getParty().size() == 1){
                reservesToParty(faction, selected);
                partyToReserves(faction, swapped);
            }else{
                faction.getReserves().remove(selected);
                partyToReserves(faction, swapped);
                faction.getParty().add(selected);
            }

        }
    }

    public void addToParty(Faction faction, Character character) throws FactionException {
        if (faction.getParty().size() >= 5) {
            throw new FactionException("Too many characters in party: " + character);
        }
        faction.getParty().add(character);
    }

    public void addToReserves(Faction faction, Character character) throws FactionException {
        if (faction.getReserves().size() >= 5) {
            throw new FactionException("Too many characters in reserves: " + character);
        }
        faction.getReserves().add(character);
    }

    private void partyToReserves(Faction faction, Character character) throws FactionException {
        if (faction.getParty().size() <= 1) return;
        faction.getParty().remove(character);
        faction.getReserves().add(character);
    }

    private void reservesToParty(Faction faction, Character character) throws FactionException {
        faction.getReserves().remove(character);
        addToParty(faction, character);
    }

    public void retire(Faction faction, Character character) {
        faction.getParty().remove(character);
        faction.getReserves().remove(character);
    }

    public void payCharacters(Faction faction, GameEnvironment env) {
        for (Character c : faction.getParty()) {
            env.setGold(env.getGold() - c.getPay());
        }
    }

    public void addToStorage(Faction faction, Item item) {
        faction.getStorage().add(item);
    }

    public int getTotalPerception(Faction faction) {
        int total = 0;
        for (Character c : faction.getParty()) {
            if (c.getStamina() != 0) {
                total += c.getPerception();
            }
        }
        return total;
    }

    public int getTotalPay(Faction faction) {
        int total = 0;
        for (Character c : faction.getParty()) {
            total += c.getPay();
        }
        return total;
    }

    public void resetNumberOfExpeditions(Faction faction) {
        for (Character c : faction.getReserves()) {
            c.resetExpeditions();
        }
    }

    public boolean isPartyAlive(Faction faction) {

        ArrayList<Character> party = faction.getParty();

        party.removeIf(c -> c.getStamina() <= 0);

        return !party.isEmpty();
    }

    public void useItem(Item item, Character character, Faction faction) {

        if (item.getEquippableStatus()) {
            faction.getStorage().remove(item);
            if (character.getHeldItem() != null) {
                Item oldItem = character.getHeldItem();
                characterService.removeEquipment(character);
                addToStorage(faction, oldItem);
                characterService.setEquipment(character, item);
            }
            else {
                characterService.setEquipment(character, item);
            }
        } else {
            faction.getStorage().remove(item);
            characterService.useTempItem(character, item);
        }
    }

    public int getLowestPay(Faction faction){
        int lowestPay = 10000;
        for (Character c : faction.getParty()) {
            if (lowestPay > c.getPay()) {
                lowestPay = c.getPay();
            }
        }
        for (Character c : faction.getReserves()) {
            if (lowestPay > c.getPay()) {
                lowestPay = c.getPay();
            }
        }
        return lowestPay;
    }

    public boolean expeditionEnd(Faction faction, int currentExpeditionNum, GameEnvironment gameEnvironment){


        if (gameEnvironment.getGold() < getLowestPay(faction)) {
            gameEnvironment.onEndScreenRequested();
            return true;
        }
        ArrayList<Character> party = faction.getParty();
        for (int i = 0; i <= party.size() - 1; i++){
            Character character = party.get(i);
            characterService.replenishStamina(character);
            character.increaseExpeditions();
            characterService.removeTempItems(character);

            // character might retire if expeditionInRow >= 3
            if (character.getExpeditionsInRow() >= 3){
                int chanceOfRetirement = random.nextInt(1,10);
                // 10% chance per expedition in row > 3
                if (chanceOfRetirement + (character.getExpeditionsInRow() - 3) >= 10){
                    retire(faction, character);
                    // notify player of retirement
                }
            }
            // chance for skill increase
            int chanceOfSkillIncrease = random.nextInt(1,5);
            if (chanceOfSkillIncrease == 1){
                int skill = random.nextInt(0,2);
                if (skill == 0){
                    characterService.increaseMaxStamina(character, currentExpeditionNum); // increase by expedition number
                } else{
                    characterService.increasePerception(character, currentExpeditionNum);
                }

            }
        }

        return faction.getParty().isEmpty() && faction.getReserves().isEmpty();
    }
}