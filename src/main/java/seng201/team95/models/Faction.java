package seng201.team95.models;

import seng201.team95.models.character.Character;
import seng201.team95.models.item.Item;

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
    private ArrayList<seng201.team95.models.character.Character> party;
    private ArrayList<seng201.team95.models.character.Character> reserves;
    private ArrayList<Item> storage;
    private String retireMessage = "";

    /**
     * Constructs the faction object and sets up new array lists full of,
     * items, party and reserve characters so game state is preserved.
     *
     * @param name string containing factions name to be stored
     */
    public Faction(String name) {
        this.name = name;
        this.party = new ArrayList<seng201.team95.models.character.Character>();
        this.reserves = new ArrayList<seng201.team95.models.character.Character>();
        this.storage = new ArrayList<Item>();
    }

    public String getRetireMessage(){return retireMessage; }

    public void setRetireMessage(String retireMessage){this.retireMessage =retireMessage;}

    public void setName(String name){ this.name = name; }

    public void setPartyCharacter(seng201.team95.models.character.Character character) { party.add(character); }

    public void setReservesCharacter(seng201.team95.models.character.Character character) { reserves.add(character); }

    public ArrayList<Item> getStorage() { return storage; }

    public ArrayList<seng201.team95.models.character.Character> getParty() { return party; }

    public ArrayList<Character> getReserves() { return reserves; }

    public String getName() { return name; }
}
