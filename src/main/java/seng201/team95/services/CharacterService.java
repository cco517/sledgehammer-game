package seng201.team95.services;

import seng201.team95.models.character.Character;
import seng201.team95.models.item.Item;

import java.util.Random;

/**
 * Service class to interact with character.
 * Handles logic for changing character stats and items
 *
 * @author Seng201 project group 95.
 */
public class CharacterService {
    private final Random random = new Random();

    /**
     * decreases characters stamina to minimum of 0
     *
     * @param character the character to decrease stamina on
     * @param damage amount to decrease character stamina by
     */
    public void decreaseStamina(Character character, int damage) {
        character.setStamina(character.getStamina() - damage);
        if (character.getStamina() < 0) {
            character.setStamina(0);
        }
    }

    /**
     * increases characters current stamina by heal up to max stamina
     *
     * @param character the character to increase stamina on
     * @param heal amount to increase character stamina by
     */
    public void increaseStamina(Character character, int heal) {
        character.setStamina(character.getStamina() + heal);
        if (character.getStamina() > character.getMaxStamina()) {
            character.setStamina(character.getMaxStamina());
        }
    }

    /**
     * increases characters Max stamina and current stamina by amount
     *
     * @param character the character to increase stamina on
     * @param amount to increase character stamina by
     */
    public void increaseMaxStamina(Character character, int amount) {
        character.setMaxStamina(character.getMaxStamina() + amount);
        increaseStamina(character, amount);
    }

    /**
     * decreases characters Max stamina and current stamina by amount to minimum of 0
     *
     * @param character the character to decrease stamina on
     * @param amount to decrease character stamina by
     */
    public void decreaseMaxStamina(Character character, int amount) {
        character.setMaxStamina(character.getMaxStamina() - amount);
        if (character.getMaxStamina() < 0) {
           character.setMaxStamina(0);
        }
        decreaseStamina(character, amount);
    }

    /**
     * add new item to character and activate it
     * if character item remove it first
     *
     * @param character the character to add item to
     * @param item to add to character
     */
    public void setEquipment(Character character, Item item){
        if (character.getHeldItem() == null) {
            character.setHeldItem(item);
            item.getItemService().equip(item, character);
        } else {
            removeEquipment(character);
            character.setHeldItem(item);
            item.getItemService().equip(character.getHeldItem(), character);
        }
    }

    /**
     * adds non-equippable item to characters' tempItems and activate it
     *
     * @param character the character to add item to
     * @param item the non-equippable item to add to character
     */
    public void useTempItem(Character character,Item item) {
        character.getTempItems().add(item);
        item.getItemService().equip(item,character);
    }

    /**
     * undoes effects of held-item and removes it from character
     *
     * @param character the character to remove item from
     */
    public void removeEquipment(Character character) {
        if (character.getHeldItem() != null) {
            character.getHeldItem().getItemService().unequip(character.getHeldItem());
            character.setHeldItem(null);
        }
    }

    /**
     * undoes effects of all temp-items and removes them from character
     *
     * @param character the character to remove items from
     */
    public void removeTempItems(Character character) {
        for (Item item : character.getTempItems()) {
            item.getItemService().unequip(item);
        }
        character.getTempItems().clear(); // Removes all items from array.
    }

    /**
     * creates a 10% that character might retire
     * per expedition in a row over 3
     *
     * @param character the character that might retire
     *
     * @return boolean returns true if character should retire
     */
    public Boolean characterRetire(Character character){
        if (character.getExpeditionsInRow() >= 3){
            int chanceOfRetirement = random.nextInt(1,10);
            return chanceOfRetirement + (character.getExpeditionsInRow() - 3) >= 10;
        }
        return false;
    }

    /**
     * 20% chance character increase a skill by currentExpeditionNum for stamina
     * or a third of that for perception.
     * 50% chance for each skill.
     *
     * @param character the character that might increase skill
     * @param currentExpeditionNum the current expedition number
     */
    public void chanceIncreaseSkill(Character character, int currentExpeditionNum){
        int chanceOfSkillIncrease = random.nextInt(0,5);
        if (chanceOfSkillIncrease == 1){
            int skill = random.nextInt(0,2);
            if (skill == 0){
                increaseMaxStamina(character, currentExpeditionNum); // increase by expedition number
            } else{
                increasePerception(character, currentExpeditionNum / 3);
            }
        }
    }

    /**
     * set current stamina to max
     *
     * @param character the character to replenish
     */
    public void replenishStamina(Character character){
        character.setStamina(character.getMaxStamina());
    }

    /**
     * increases characters perception by amount
     *
     * @param character the character to replenish
     * @param amount the amount to increase perception by
     */
    public void increasePerception(Character character, int amount){
        character.setPerception(character.getPerception() + amount);
    }

    /**
     * decreases characters perception by amount to a minimum of 0
     *
     * @param character the character to replenish
     * @param amount the amount to decrease perception by
     */
    public void decreasePerception(Character character, int amount){
        character.setPerception(character.getPerception() - amount);
        if (character.getPerception() < 0){
            character.setPerception(0);
        }
    }
}
