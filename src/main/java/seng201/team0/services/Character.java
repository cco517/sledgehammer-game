package seng201.team0.services;

public class Character {

    private String name;
    private int age;
    private int stamina;
    private int perception;
    private int hiringCost;
    private int pay;
    private int maxStamina;

    public Character(String name, int age, int stamina, int maxStamina, int perception, int hiringCost, int pay) {
        this.name = name;
        this.age = age;
        this.stamina = stamina;
        this.maxStamina = maxStamina;
        this.perception = perception;
        this.hiringCost = hiringCost;
        this.pay = pay;
    }
    public int decreaseStamina(int damage) {
        stamina -= damage;
        if (stamina <= 0) {
           return 0;
        }
        else {
            return stamina;
        }
    }
    public int increaseStamina(int heal) {
        stamina += heal;
        if (stamina >= maxStamina) {
            return maxStamina;
        }
        else {
            return stamina;
        }
    }

    public resetStats() {

   } //Function to reset a characters stats will need to be stored beforehand.


}
