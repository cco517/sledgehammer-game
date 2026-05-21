package seng201.team95.services;

import seng201.team95.exceptions.FactionException;
import seng201.team95.models.character.Character;
import seng201.team95.models.GameEnvironment;
import seng201.team95.models.item.Item;
import seng201.team95.models.Faction;

import java.util.ArrayList;

/**
 * Service Class for Faction
 * handles logic for moving character between Party and Reserves
 * as well as adding / removing characters and items
 *
 * @author seng201 team 95
 */
public class FactionService {

    CharacterService characterService = new CharacterService();

    /**
     * swaps characters between party and reserves
     * if swapped or selected null moves the other between party and reserves
     * or reserves and party
     * if both null or in same list do nothing
     *
     * @param faction the faction storing inventory, party and reserves
     * @param selected the currently selected character
     * @param swapped the character intending to swap
     */
    public void swap(Faction faction, Character selected, Character swapped) throws FactionException {

        boolean selectedInParty = faction.getParty().contains(selected);
        boolean swappedInParty = swapped != null && faction.getParty().contains(swapped);

        if (swapped == null) {
            if (selectedInParty && faction.getParty().size() > 1) {
                partyToReserves(faction, selected);
            } else if (selectedInParty) {
                return;
            }
            else {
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

    /**
     * adds character to party if party has
     * less than five other characters
     *
     * @param faction the faction storing party
     * @param character to add to party
     */
    public void addToParty(Faction faction, Character character) throws FactionException {
        if (faction.getParty().size() >= 5) {
            throw new FactionException("Too many characters in party: " + character);
        }
        faction.getParty().add(character);
    }

    /**
     * adds character to reserves if reserves has
     * less than five other characters
     *
     * @param faction the faction storing reserves
     * @param character to add to reserves
     */
    public void addToReserves(Faction faction, Character character) throws FactionException {
        if (faction.getReserves().size() >= 5) {
            throw new FactionException("Too many characters in reserves: " + character);
        }
        faction.getReserves().add(character);
    }

    /**
     * removes character from party and adds them to reserves
     * only if there are other characters in party
     *
     * @param faction the faction storing party and reserves
     * @param character to be moved
     */
    private void partyToReserves(Faction faction, Character character) throws FactionException {
        if (faction.getParty().size() <= 1) return;
        faction.getParty().remove(character);
        faction.getReserves().add(character);
    }

    /**
     * removes character from reserves and adds them to party
     *
     * @param faction the faction storing party and reserves
     * @param character to be moved
     */
    private void reservesToParty(Faction faction, Character character) throws FactionException {
        faction.getReserves().remove(character);
        addToParty(faction, character);
    }

    /**
     * removes character from reserves and party if there is
     * at least one other character in party and creates
     * retirement message or add name to message
     *
     * @param faction the faction storing party and reserves
     * @param character to be removed
     */
    public void retire(Faction faction, Character character) {
        if (faction.getParty().size() != 1 || !faction.getParty().contains(character)){
            faction.getParty().remove(character);
            faction.getReserves().remove(character);
            if (faction.getRetireMessage().isEmpty()){
                faction.setRetireMessage(character.getName() + " Retired");
            }else{
                faction.setRetireMessage(character.getName() + ", " + faction.getRetireMessage());
            }
        }
    }

    /**
     * decreases gold by amount equal to pay of each
     * character in party
     *
     * @param faction the faction storing party
     * @param env the current state of the game
     */
    public void payCharacters(Faction faction, GameEnvironment env) {
        for (Character c : faction.getParty()) {
            env.setGold(env.getGold() - c.getPay());
        }
    }

    public void addToStorage(Faction faction, Item item) {
        faction.getStorage().add(item);
    }

    /**
     * returns the combined perception of characters in party
     *
     * @param faction the faction storing party
     *
     * @return int the total perception of characters in party
     */
    public int getTotalPerception(Faction faction) {
        int total = 0;
        for (Character c : faction.getParty()) {
            if (c.getStamina() != 0) {
                total += c.getPerception();
            }
        }
        return total;
    }

    /**
     * returns the combined pay of characters in party
     *
     * @param faction the faction storing party
     *
     * @return int the total pay of characters in party
     */
    public int getTotalPay(Faction faction) {
        int total = 0;
        for (Character c : faction.getParty()) {
            total += c.getPay();
        }
        return total;
    }

    /**
     * resets num of expedition for each character in reserves
     *
     * @param faction the faction storing reserves
     */
    public void resetNumberOfExpeditions(Faction faction) {
        for (Character c : faction.getReserves()) {
            c.resetExpeditions();
        }
    }

    /**
     * removes all characters in party with 0 stamina
     * return false if party is empty
     *
     * @param faction the faction storing party
     *
     * @return boolean true if party still has characters
     */
    public boolean isPartyAlive(Faction faction) {

        ArrayList<Character> party = faction.getParty();

        party.removeIf(c -> c.getStamina() <= 0);

        return !party.isEmpty();
    }

    /**
     * if item is equippable and character has item move old item to storage then
     * move new item to character, if character has no item add new item
     * if not equippable add item to character tempItem list
     *
     * @param item the new item to be used
     * @param character the character to use item on
     * @param faction the faction containing storage
     */
    public void useItem(Item item, Character character, Faction faction) {
        faction.getStorage().remove(item);
        if (item.getEquippableStatus()) {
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
            characterService.useTempItem(character, item);
        }
    }

    /**
     * finds the lowest pay of all characters in party and reserves
     *
     * @param faction the faction containing party and reserves
     *
     * @return int the lowest pay of all characters
     */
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

    /**
     * If player doesn't have enough gold to pay cheapest character expedition ends
     * otherwise characters in party prepare for next expedition and have a chance
     * to do a random event such as increase skill or retire.
     * If no characters remain in the party expedition ends.
     *
     * @param faction the faction containing party and reserves
     * @param currentExpeditionNum the current expedition number
     * @param gameEnvironment the current state of the game
     *
     * @return boolean true if expedition should end
     */
    public boolean expeditionEnd(Faction faction, int currentExpeditionNum, GameEnvironment gameEnvironment){
        if (gameEnvironment.getGold() < getLowestPay(faction)) {
            gameEnvironment.onEndScreenRequested();
            return true;
        }
        faction.setRetireMessage("");
        ArrayList<Character> party = faction.getParty();
        for (int i = 0; i <= party.size() - 1; i++){
            Character character = party.get(i);
            characterService.replenishStamina(character);
            character.increaseExpeditions();
            characterService.removeTempItems(character);
            if (characterService.characterRetire(character)){
                    retire(faction, character);
            }
            characterService.chanceIncreaseSkill(character, currentExpeditionNum);

        }
        return faction.getParty().isEmpty() && faction.getReserves().isEmpty();
    }
}