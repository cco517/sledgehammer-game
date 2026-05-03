package seng201.team0.models;

public class Item {
    private String name;
    private Rarity rarity;
    private int price;
    private int buff;
    private Character character;

    public Item(String name, Rarity rarity, int price, int buff){
        this.name = name;
        this.rarity = rarity;
        this.price = price;
        this.buff = buff;
    }

    public void setCharacter(Character character) {
        this.character = character;
    }

    public Rarity getRarity(){ return rarity; }

    public String getName(){ return name; }

    public int getPrice(){ return price; }


}
