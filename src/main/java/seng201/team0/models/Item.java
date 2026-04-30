package seng201.team0.models;

public class Item {
    private String name;
    private String rarity;  // rarity can be a record of name and chance of appearing
//    private int max_uses;
//    private int uses;
    private int price;

    public Item(String name, String rarity, int max_uses, int price){
        this.name = name;
        this.rarity = rarity;
//        this.max_uses = max_uses;
        this.price = price;
//        uses = 0;
    }

    public void use(){
        increaseUses();
        // overridden by child class
    }

    public void increaseUses(){ uses++; }

    public String getRarity(){ return rarity; }

    public String getName(){ return name; }

    public int getPrice(){ return price; }


}
