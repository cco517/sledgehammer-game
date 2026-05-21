package seng201.team0.services;

import seng201.team0.models.Character;
import seng201.team0.models.Item;
import seng201.team0.models.Stat;

public class ItemService {

    public void equip(Item item, Character character) { //This function should not be called
        item.setCharacter(character)    ;   // Instead call equip method within the character class
        if (item.getStatType() == Stat.STAMINA) {
            character.getCharacterService().increaseMaxStamina(character, item.getStatIncrease());
        } else {
            character.getCharacterService().increasePerception(character, item.getStatIncrease());
        }
    }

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
