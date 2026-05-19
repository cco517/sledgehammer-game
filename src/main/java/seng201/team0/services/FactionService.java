package seng201.team0.services;

import seng201.team0.exceptions.FactionException;
import seng201.team0.models.Character;
import seng201.team0.models.GameEnvironment;
import seng201.team0.models.Item;
import seng201.team0.models.Faction;

public class FactionService {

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

    public void partyToReserves(Faction faction, Character character) throws FactionException {
        faction.getParty().remove(character);
        addToReserves(faction, character);
    }

    public void reservesToParty(Faction faction, Character character) throws FactionException {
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
}