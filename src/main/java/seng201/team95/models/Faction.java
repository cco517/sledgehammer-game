package seng201.team95.models;

import java.util.ArrayList;

/**
 * Faction is a simple container class that holds information about the current faction state
 *
 * Responsible for keeping track of party and reserve characters.
 * As well as storage of items all of the logic for this class is outsourced to the faction service class.
 *
 * @author seng201 team 95
 */
public class Faction {

    private String name;
    private ArrayList<Character> party;
    private ArrayList<Character> reserves;
    private ArrayList<Item> storage;

    /**
     * Constructs the faction object and sets up new array lists full of,
     * items, party and reserve characters so game state is preserved.
     *
     * @param name string containing factions name to be stored
     */
    public Faction(String name) {
        this.name = name;
        this.party = new ArrayList<Character>();
        this.reserves = new ArrayList<Character>();
        this.storage = new ArrayList<Item>();
    }

    public void setName(String name){ this.name = name; }

    public void setPartyCharacter(Character character) { party.add(character); }

    public void setReservesCharacter(Character character) { reserves.add(character); }

    public ArrayList<Item> getStorage() { return storage; }

    public ArrayList<Character> getParty() { return party; }

    public ArrayList<Character> getReserves() { return reserves; }

    public String getName() { return name; }
}
