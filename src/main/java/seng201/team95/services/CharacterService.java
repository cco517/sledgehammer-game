package seng201.team95.services;

import seng201.team95.models.Character;
import seng201.team95.models.Item;

import java.util.Random;

/**
 * Service class to interact with character
 * @author Seng201 project group 95.
 */
public class CharacterService {
    private final Random random = new Random();

    public void decreaseStamina(Character character, int damage) {
        character.setStamina(character.getStamina() - damage);
        if (character.getStamina() < 0) {
            character.setStamina(0);
        }
    }

    public void increaseStamina(Character character, int heal) {
        character.setStamina(character.getStamina() + heal);
        if (character.getStamina() > character.getMaxStamina()) {
            character.setStamina(character.getMaxStamina());
        }
    }

    public void increaseMaxStamina(Character character, int amount) {
        character.setMaxStamina(character.getMaxStamina() + amount);
        increaseStamina(character, amount);
    }

    public void decreaseMaxStamina(Character character, int amount) {
        character.setMaxStamina(character.getMaxStamina() - amount);
        if (character.getMaxStamina() < 0) {
           character.setMaxStamina(0);
        }
        decreaseStamina(character, amount);
    }
    public void setEquipment(Character character, Item item){
        if (character.getHeldItem() == null) {            //And there is no held item already
            character.setHeldItem(item);
            item.getItemService().equip(item, character);     //Equip it and use the item
        } else {
            removeEquipment(character);
            character.setHeldItem(item);
            item.getItemService().equip(character.getHeldItem(), character);
        }
    }

    public void useTempItem(Character character,Item item) {
        character.getTempItems().add(item);
        item.getItemService().equip(item,character);
    }

    public void removeEquipment(Character character) {
        if (character.getHeldItem() != null) {
            character.getHeldItem().getItemService().unequip(character.getHeldItem());
            character.setHeldItem(null);
        }
    }

    public void removeTempItems(Character character) {
        for (Item item : character.getTempItems()) {
            item.getItemService().unequip(item);
        }
        character.getTempItems().clear(); // Removes all items from array.
    }

    public Boolean characterRetire(Character character){
        if (character.getExpeditionsInRow() >= 3){
            int chanceOfRetirement = random.nextInt(1,10);
            // 10% chance per expedition in row > 3
            return chanceOfRetirement + (character.getExpeditionsInRow() - 3) >= 10;
        }
        return false;
    }

    public void chanceIncreaseSkill(Character character, int currentExpeditionNum){
        int chanceOfSkillIncrease = random.nextInt(1,5);
        if (chanceOfSkillIncrease == 1){
            int skill = random.nextInt(0,2);
            if (skill == 0){
                increaseMaxStamina(character, currentExpeditionNum); // increase by expedition number
            } else{
                increasePerception(character, currentExpeditionNum);
            }
        }
    }

    public void replenishStamina(Character character){
        character.setStamina(character.getMaxStamina());
    }

    public void increasePerception(Character character, int amount){
        character.setPerception(character.getPerception() + amount);
    }

    public void decreasePerception(Character character, int amount){
        character.setPerception(character.getPerception() - amount);
        if (character.getPerception() < 0){
            character.setPerception(0);
        }
    }
}
