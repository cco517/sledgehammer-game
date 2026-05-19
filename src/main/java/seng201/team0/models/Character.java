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

    public void setEquipment(Item item){
        if (item.getEquippableStatus()) {       //If its equippable
            if (heldItem == null) {            //And there is no held item already
                this.heldItem = item;
                item.equip(this);     //Equip it and use the item
            } else {
                removeEquipment();
                setEquipment(item);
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

    public void die(){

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

    public void setExpeditionsInRow(int expeditionsInRow) {this.expeditionsInRow = expeditionsInRow;}

    public void setStamina(int stamina){this.stamina = stamina; }

    public void setMaxStamina(int maxStamina){this.maxStamina = maxStamina; }

    public void setPerception(int perception){this.perception = perception; }

}
