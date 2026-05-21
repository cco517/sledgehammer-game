package seng201.team0.services;

import seng201.team0.models.Character;

/**
 * Service class to interact with character
 * @author Seng201 project group 95.
 */
public class CharacterService {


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
