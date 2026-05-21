package seng201.team0.services;

import seng201.team0.models.Character;
import seng201.team0.models.Item;
import seng201.team0.models.Stat;

public class ItemService {
    private final CharacterService characterService = new CharacterService();

    public void equip(Item item, Character character) { //This function should not be called
        item.setCharacter(character)    ;   // Instead call equip method within the character class
        if (item.getStatType() == Stat.STAMINA) {
            characterService.increaseMaxStamina(character, item.getStatIncrease());
        } else {
            characterService.increasePerception(character, item.getStatIncrease());
        }
    }

    public void unequip(Item item) { // This should not be used if the item is equippable
        Stat statType = item.getStatType();
        switch (statType) {
            case Stat.STAMINA:
                characterService.decreaseMaxStamina(item.getCharacter(), item.getStatIncrease());
                break;
            case Stat.PERCEPTION:
                characterService.decreasePerception(item.getCharacter(), item.getStatIncrease());
                break;
        }
        item.setCharacter(null);
    }
}
