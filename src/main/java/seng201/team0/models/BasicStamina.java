package seng201.team0.models;

public class BasicStamina extends Item implements Usable{
    private String name;
    private Rarity rarity;
    private int price;
    private int buff;
    private Character character;

    public BasicStamina(Rarity rarity){
        super("BasicStamina", rarity, 20, 1);
    }

    public void use() {
        character.increaseMaxStamina(buff);
    }

    public void unUse(){
        character.decreaseMaxStamina(buff);
    }

    public void setCharacter(Character character) {
        this.character = character;
    }
}
