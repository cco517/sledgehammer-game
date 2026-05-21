package seng201.team95.services;

import seng201.team95.models.Character;
import seng201.team95.models.Item;
import seng201.team95.models.Stat;

/**
 * Service Class for Item
 * handles logic for connection with characters
 *
 * @author seng201 team95
 */
public class ItemService {

    /**
     * adds item to character and increases the characters stat by items given value
     *
     * @param item the item the method is used on
     * @param character the character the item will be equipped to
     *
     * @author seng201 team95
     */
    public void equip(Item item, Character character) {
        item.setCharacter(character);
        if (item.getStatType() == Stat.STAMINA) {
            character.getCharacterService().increaseMaxStamina(character, item.getStatIncrease());
        } else {
            character.getCharacterService().increasePerception(character, item.getStatIncrease());
        }
    }

    /**
     * gets stat of item and decreases characters stat by given value
     * then removes item from character
     *
     * @param item the item the method is used on
     *
     * @author seng201 team95
     */
    public void unequip(Item item) { // This should not be used if the item is equippable
        Stat statType = item.getStatType();
        switch (statType) {
            case Stat.STAMINA:
                item.getCharacter().getCharacterService().decreaseMaxStamina(item.getCharacter(), item.getStatIncrease());
                break;
            case Stat.PERCEPTION:
                item.getCharacter().getCharacterService().decreasePerception(item.getCharacter(), item.getStatIncrease());
                break;
        }
        item.setCharacter(null);
    }
}
