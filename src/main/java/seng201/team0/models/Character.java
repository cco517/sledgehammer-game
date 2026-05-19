package seng201.team0.models;

import java.util.ArrayList;

public class Character {

    private String name;
    private int stamina;
    private int maxStamina;
    private int perception;
    private final int hiringCost;
    private final int pay;
    private int expeditionsInRow;
    private Item heldItem;
    private ArrayList<Item> tempItems;

    public Character(String name, int stamina, int perception, int hiringCost, int pay) {
        this.name = name;
        this.stamina = stamina;
        this.maxStamina = stamina;
        this.perception = perception;
        this.hiringCost = hiringCost;
        this.pay = pay;
        this.heldItem = null;
        expeditionsInRow = 0;
        this.tempItems = new ArrayList();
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

    public void replenishStamina(){
        stamina = maxStamina;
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

    public void setEquipment(Item item){
        if (item.getEquippableStatus()) {       //If its equippable
            if (heldItem == null) {            //And there is no held item already
                this.heldItem = item;
                item.equip(this);     //Equip it and use the item
            } else {
                System.out.println(name + " already has an item");
            }
        } else {
            tempItems.add(item);            //If not equippable use item and add to tempItems
            item.equip(this);       //Then use the item
        }
    }

    public void removeEquipment() {
        if (heldItem != null){
            heldItem.unequip();
            heldItem = null;
        }else{
            System.out.println(name + " has no item");
        }
    }

    public void removeTempItems() {
        for (Item item : tempItems) {
            item.unequip();
        }
        tempItems.clear(); // Removes all items from array.
    }

    public void increaseExpeditions(){
        expeditionsInRow ++;
    }

    public void resetExpeditions(){
        expeditionsInRow = 0;
    }


    public int getHiringCost() { return hiringCost; }

    public int getPay(){ return pay; }

    public String getName() {
        return name;
    }

    public int getStamina() { return stamina; }

    public int getMaxStamina() { return maxStamina; }

    public int getPerception() { return perception; }

    public Item getHeldItem() {
        if (heldItem != null){
            return heldItem;
        }else{
            System.out.println(name + " does not have an item");
            return null;
        }
    }

    public ArrayList<Item> getTempItems() { return tempItems; }

    public int getExpeditionsInRow() { return expeditionsInRow; }

    public void setName(String name) { this.name = name; }
}
