package seng201.team0.models;

import seng201.team0.services.CharacterService;

public class Item{
    private String name;
    private int price;
    private Character character;
    private int statIncrease;
    private Stat statType;
    private boolean equippable;
    private final CharacterService characterService = new CharacterService();

    public Item(String name, int price, Stat statType, int statIncrease, boolean equippable){
        this.name = name;
        this.price = price;
        this.statIncrease = statIncrease;
        this.statType = statType;
        this.equippable = equippable;
    }

    public void equip(Character character) { //This function should not be called
        this.character = character;       // Instead call equip method within the character class
        if (statType == Stat.STAMINA) {
            characterService.increaseMaxStamina(character, statIncrease);
        } else {
            characterService.increasePerception(character, statIncrease);
        }
    }


    public void unequip() { // This should not be used if the item is equippable
        switch (statType) {
            case Stat.STAMINA:
                characterService.decreaseMaxStamina(character, statIncrease);
            case Stat.PERCEPTION:
                characterService.decreasePerception(character, statIncrease);
        }
        System.out.println(character.getPerception() + character.getStamina());
    }

    public String getName() { return name; }

    public int getPrice() { return price; }

    public boolean getEquippableStatus() { return equippable; }

    public Stat getStatType() { return statType; }

    public int getStatIncrease() { return statIncrease; }


}
