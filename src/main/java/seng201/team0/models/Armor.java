package seng201.team0.models;

public class Armor extends Item implements Usable{

    private String name;
    private Rarity rarity;
    private int price;
    private int buff;
    private Character character;

    public Armor(Rarity rarity){
        super("Armor", rarity, 75, 1);
    }

    public void use(){
        character.increaseMaxStamina(buff);
    }

    public void unUse(){
        character.decreaseMaxStamina(buff);
    }

    public void setCharacter(Character character) {
        this.character = character;
    }
}
