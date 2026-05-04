package seng201.team0.models;

public class Character {

    private String name;
    private int stamina;
    private int maxStamina;
    private int perception;
    private int hiringCost;
    private int pay;
    private int expeditionsInRow;
    private Usable held_item;

    public Character(String name, int stamina, int perception, int hiringCost, int pay, Useable heldItem) {
        this.name = name;
        this.stamina = stamina;
        this.maxStamina = stamina;
        this.perception = perception;
        this.hiringCost = hiringCost;
        this.pay = pay;
        this.held_item = heldItem;
        expeditionsInRow = 0;
    }

    public void decreaseStamina(int damage) {
        stamina -= damage;
        if (stamina < 0) {
           stamina =  0;
        }
    }

    public void increaseStamina(int heal) {
        stamina += heal;
        if (stamina > maxStamina) {
            stamina = maxStamina;
        }
    }

// could use increase stat class instead as they will be similar

    public void increaseMaxStamina(int amount) {
        maxStamina += amount;
        increaseStamina(amount);
    }

    public void decreaseMaxStamina(int amount) {
        maxStamina -= amount;
        if (maxStamina < 0) {
            maxStamina = 0;
        }
        decreaseStamina(amount); //This breaks if MaxStamina decreases by more than the character has left
    }

    public void increasePerception(int amount){
        perception += amount;
    }

    public void decreasePerception(int amount){
        perception -= amount;
        if (perception < 0){
            perception = 0;
        }
    }

    public void addEquipment(Usable item){
        if (held_item == null){
            this.held_item = item;
            held_item.setCharacter(this);
            held_item.use();  // implemented by individual item
        }else{
            System.out.println(name + " already has an item");
        }
    }

    public void removeEquipment(){
        if (held_item != null){
            held_item.unUse();
        }else{
            System.out.println(name + " has no item");
        }
    }


    public int getHiringCost() { return hiringCost; }

    public void increaseExpeditions(){
        expeditionsInRow ++;
    }

    public void resetExpeditions(){
        expeditionsInRow = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) { this.name = name; }
}
