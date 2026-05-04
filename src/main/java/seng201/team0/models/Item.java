package seng201.team0.models;

public class Item implements Usable{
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

    public void setCharacter(Character character) {
        this.character = character;
    }

    public String getName(){ return name; }

    public int getPrice(){ return price; }

}
