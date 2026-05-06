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

    public String use() {
        if (!equippable) {
            GameEnvironment.addInUse(this); // need to connect GameEnvironment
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

        public void unUse() {
            switch (statType) {
                case "stamina":
                    character.decreaseMaxStamina(statIncrease);
                    break;
                case "perception":
                    character.decreasePerception(statIncrease);
            }
        }


        public void setCharacter(Character character){
            this.character = character;
        }

        public String getName() { return name; }

        public int getPrice() { return price; }
    }
}
