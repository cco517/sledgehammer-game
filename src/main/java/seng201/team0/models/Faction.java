package seng201.team0.models;
import seng201.team0.exceptions.FactionException;

import java.util.ArrayList;

public class Faction {

    private String name;
    private ArrayList<Character> party;
    private ArrayList<Character> reserves;
    private ArrayList<Item> storage;
    private int storageSize = 0;
    private int partySize = 0;  // do we need partysize?
    private int reservesSize = 0;
    private int gold;


    public Faction(String name) {
        this.name = name;
        this.party = new ArrayList<Character>();
        this.reserves = new ArrayList<Character>();
        this.storage = new ArrayList<Item>();
    }

    public void addToParty(Character character) throws FactionException {
        if (partySize + 1 > 5) {
            throw new FactionException("Too many characters in party. " + character + " could not be added.");
        } else {
            party.addLast(character);
            partySize++;
        }
    }

    public void addToReserves(Character character) throws FactionException {
        if (reservesSize + 1 > 5) {
            throw new FactionException("Too many characters in reserves. " + character + " could not be added.");
        } else {
            reserves.addLast(character);
            reservesSize++;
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

    public void addToStorage(Item item) {
        storage.add(item);
        storageSize++;
    }

    public int getTotalPerception() {
        int totalPerception = 0;
        for( int i = 0; i <= partySize; i++){
            totalPerception += party.get(i).getPerception();
        }
        return totalPerception;
    }
    public ArrayList<Item> getStorage() { return storage; }
    public ArrayList<Character> getParty() { return party; }
    public ArrayList<Character> getReserves() { return reserves; }
}
