package seng201.team0.models;

public class Item{
    private String name;
    private int price;
    private Character character;
    private int statIncrease;
    private String statType;
    private boolean equippable;

    public Item(String name, int price, String statType, int statIncrease, boolean equippable){
        this.name = name;
        this.price = price;
        this.statIncrease = statIncrease;
        this.statType = statType;
        this.equippable = equippable;
    }

    public void equip(Character character) { //This function should not be called
        this.character = character;       // Instead call equip method within the character class
        if (statType == "stamina") {
            character.increaseMaxStamina(statIncrease);
        } else {
            character.increasePerception(statIncrease);
        }
    }


    public void unequip() { // This should not be used if the item is equippable
        switch (statType) {
            case "stamina":
                character.decreaseMaxStamina(statIncrease);
            case "perception":
                character.decreasePerception(statIncrease);
        }
    }

    public String getName() { return name; }

    public int getPrice() { return price; }

    public boolean getEquippableStatus() { return equippable; }
}
