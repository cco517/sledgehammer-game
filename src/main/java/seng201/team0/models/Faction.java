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

    public void removeFromParty (Character character) { party.remove(character); }

    public void setName(String name){ this.name = name; }

    public void setPartyCharacter(Character character) { party.add(character); }

    public void setReservesCharacter(Character character) { reserves.add(character); }

    public ArrayList<Item> getStorage() { return storage; }

    public ArrayList<Character> getParty() { return party; }

    public ArrayList<Character> getReserves() { return reserves; }

    public String getName() { return name; }
}
