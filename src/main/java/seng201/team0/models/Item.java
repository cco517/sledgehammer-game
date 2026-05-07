package seng201.team0.models;

public class Item{
    private final GameEnvironment gameEnvironment;
    private String name;
    private int price;
    private Character character;
    private int statIncrease;
    private String statType;
    private boolean equippable;

    public Item(String name, int price, String statType, int statIncrease, boolean equippable, final GameEnvironment gameEnvironment){
        this.name = name;
        this.price = price;
        this.statIncrease = statIncrease;
        this.statType = statType;
        this.equippable = equippable;
        this.gameEnvironment = gameEnvironment;
    }

    public void use(Character character) {
        this.character = character;
        if (!equippable) {
            gameEnvironment.addInUse(this); // need to connect GameEnvironment
            //Instead of connecting game environment,
            // call use with character so that it sets it to the object.
        } else { //Else needed?
            switch (statType) {
                case "stamina":
                    character.increaseMaxStamina(statIncrease);
                    break;
                case "perception":
                    character.increasePerception(statIncrease);
            }
        }
    }

    public void unUse(){
        switch (statType) {
            case "stamina":
                character.decreaseMaxStamina(statIncrease);
                break;
            case "perception":
                character.decreasePerception(statIncrease);
        }
    }

    public String getName() { return name; }

    public int getPrice() { return price; }
}
