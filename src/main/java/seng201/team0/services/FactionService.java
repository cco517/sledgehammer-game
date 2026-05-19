package seng201.team0.services;

import seng201.team0.exceptions.FactionException;
import seng201.team0.models.Character;
import seng201.team0.models.GameEnvironment;
import seng201.team0.models.Item;
import seng201.team0.models.Faction;

public class FactionService {

    public void swap(Faction faction, Character selectedCharacter, Character swappedCharacter) throws FactionException {

        boolean selectedInParty = faction.getParty().contains(selectedCharacter);
        boolean swappedInParty = faction.getParty().contains(swappedCharacter);
        // If we are swapping with null just move selectedCharacter to opposite group
        if (swappedCharacter == null) {
            if (faction.getParty().contains(selectedCharacter)) {
                partyToReserves(faction, selectedCharacter);
            } else if (faction.getReserves().contains(selectedCharacter)) {
                reservesToParty(faction, selectedCharacter);
            }
            return;
        }
        if (selectedInParty == swappedInParty) {
            return;
        }
        if (selectedInParty) {
            partyToReserves(faction, selectedCharacter);
            reservesToParty(faction, swappedCharacter);
        } else {
            reservesToParty(faction, selectedCharacter);
            partyToReserves(faction, swappedCharacter);
        }
    }

    private void addToParty(Faction faction, Character character) throws FactionException {
        if (faction.getParty().size() >= 5) {
            throw new FactionException("Too many characters in party: " + character);
        }
        faction.getParty().add(character);
    }

    private void addToReserves(Faction faction, Character character) throws FactionException {
        if (faction.getReserves().size() >= 5) {
            throw new FactionException("Too many characters in reserves: " + character);
        }
        faction.getReserves().add(character);
    }

    private void partyToReserves(Faction faction, Character character) throws FactionException {
        faction.getParty().remove(character);
        addToReserves(faction, character);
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
        for (Character c : faction.getParty()) {
            if (c.getStamina() > 0) {
                return true;
            }
        }
        return false;
    }

    public void useItem(Item item, Character character, Faction faction) {
        if (character.getHeldItem() != null) {
            character.setEquipment(item);
        } else {
            Item oldItem = character.getHeldItem();
            character.removeEquipment();
            addToStorage(faction, oldItem);
            character.setEquipment(item);
        }
    }

    public boolean isInParty(Faction faction, Character character) {
        return faction.getParty().contains(character);
    }

    public boolean isInReserves(Faction faction, Character character) {
        return faction.getReserves().contains(character);
    }
}