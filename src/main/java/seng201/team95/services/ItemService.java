package seng201.team95.services;

import seng201.team95.models.Character;
import seng201.team95.models.Item;
import seng201.team95.models.Stat;

public class ItemService {

    public void equip(Item item, Character character) {
        item.setCharacter(character);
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
