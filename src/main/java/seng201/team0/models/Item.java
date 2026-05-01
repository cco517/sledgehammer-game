package seng201.team0.models;

public class Item {
    private String name;
    private Rarity rarity;  // rarity can be a record of name and chance of appearing.
    private int price;

    public Item(String name, Rarity rarity, int price){
        this.name = name;
        this.rarity = rarity;
        this.price = price;
    }

    public void use(){
        increaseUses();
        // overridden by child class
    }

    public void increaseUses(){ uses++; }

    public Rarity getRarity(){ return rarity; }

    public String getName(){ return name; }

    public int getPrice(){ return price; }


}
