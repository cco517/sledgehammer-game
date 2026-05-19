package seng201.team0.models;
import seng201.team0.exceptions.FactionException;

import java.lang.classfile.instruction.CharacterRange;
import java.util.ArrayList;

public class Faction {

    private String name;
    private ArrayList<Character> party;
    private ArrayList<Character> reserves;
    private ArrayList<Item> storage;


    public Faction(String name) {
        this.name = name;
        this.party = new ArrayList<Character>();
        this.reserves = new ArrayList<Character>();
        this.storage = new ArrayList<Item>();
    }

    public void addToParty(Character character) throws FactionException {
        if (party.size() + 1 > 5) {
            throw new FactionException("Too many characters in party. " + character + " could not be added.");
        } else {
            party.addLast(character);
        }
    }

    public void addToReserves(Character character) throws FactionException {
        if (reserves.size() + 1 > 5) {
            throw new FactionException("Too many characters in reserves. " + character + " could not be added.");
        } else {
            reserves.addLast(character);
        }
    }

    public void partyToReserves(Character character) {
        try {
            addToReserves(character);
            party.remove(character); //Raises an error if character not in party. Should be checked before it is called.
            System.out.println(character + " was added to reserves.");
        } catch (FactionException e) {
            System.out.println(e.getMessage());
        }
    }

    public void reservesToParty(Character character) {
        try {
            addToParty(character);
            reserves.remove(character); //Raises an error if character not in reserves. Should be checked before it is called.
            System.out.println(character + " was added to party.");
        } catch (FactionException e) {
            System.out.println(e.getMessage());
        }
    }

    //Again the function calling retire() will need to check the character is in the faction.
    public void retire(Character character) {
        if (party.contains(character)) {
            party.remove(character);
        } else {
            reserves.remove(character);
        }
        System.out.println(character + ", " + name + " thanks you for your service");
    }

    public void payCharacters(GameEnvironment gameEnvironment){
        for (Character character : party){
            gameEnvironment.setGold(gameEnvironment.getGold() - character.getPay());
        }
    }

    public void addToStorage(Item item) {
        storage.add(item);
    }

    public int getTotalPerception() {
        int totalPerception = 0;
        for(Character character : party){
            if (character.getStamina() != 0){
                totalPerception += character.getPerception();
            }
        }
        return totalPerception;
    }

    public int getTotalPay(){
        int totalPay = 0;
        for (Character character : party){
            totalPay += character.getPay();
        }
        return totalPay;
    }

    public void resetNumberOfExpeditions(){
        for(Character character : reserves){
            character.resetExpeditions();
        }
    }

    public Boolean isPartyAlive(){
        for (Character character : party){
            if (character.getStamina() == 0){
                return false;
            }
        }
        return true;
    }

    public void setName(String name){ this.name = name; }

    public ArrayList<Item> getStorage() { return storage; }
    public ArrayList<Character> getParty() { return party; }
    public ArrayList<Character> getReserves() { return reserves; }
}
