package seng201.team95.models.character;

import seng201.team95.models.Rarity;

import java.util.List;
import java.util.Random;
/**
 * CharacterCreator is responsible for generating Character instances based on rarity.
 *
 * It randomly selects a character name from a predefined pool for each rarity tier,
 * then builds the corresponding Character object with preset stats.
 *
 * Implements a pseudo builder pattern.
 *
 * This class acts as a simple factory for Characters used in the game.
 *
 * @author seng201 team95
 */
public class CharacterCreator {

    protected final List<String> commonCharacters = List.of("Ranger", "Infantry");
    protected final List<String> rareCharacters = List.of("Thief");
    protected final List<String> epicCharacters = List.of("Space Marine Biologist");
    protected final List<String> legendaryCharacters = List.of("Doom Bringer");
    private final Random random = new Random();

    /**
     * Creates a random Character based on the given rarity.
     *
     * @param rarity the rarity used to generate a character from a list
     * @return a newly created Character instance matching that rarity
     *
     * If the rarity is unknown, a default empty Character is returned.
     */
    public seng201.team95.models.character.Character createCharacter(Rarity rarity){
        switch (rarity){
            case Rarity.COMMON:
                return findCharacter(commonCharacters.get(random.nextInt(0,commonCharacters.size())));
            case Rarity.RARE:
                return findCharacter(rareCharacters.get(random.nextInt(0,rareCharacters.size())));
            case Rarity.EPIC:
                return findCharacter(epicCharacters.get(random.nextInt(0,epicCharacters.size())));
            case Rarity.LEGENDARY:
                return findCharacter(legendaryCharacters.get(random.nextInt(0,legendaryCharacters.size())));
            default:
                return findCharacter("");
        }
    }

    /**
     * Finds and constructs a Character based on its name.
     *
     * @param name the name of the character to create
     * @return a Character object with predefined stats, or a default empty Character if unknown
     */
    public seng201.team95.models.character.Character findCharacter(String name){
        switch (name) {
            case "Ranger":
                return new seng201.team95.models.character.Character("Ranger", 15, 6, 30, 5);
            case "Infantry":
                return new seng201.team95.models.character.Character("Infantry", 20, 3, 30, 5);
            case "Thief":
                return new seng201.team95.models.character.Character("Thief", 25, 6, 50, 10);
            case "Space Marine Biologist":
                return new seng201.team95.models.character.Character("Space Marine Biologist", 30, 6, 60, 20);
            case "Doom Bringer":
                return new seng201.team95.models.character.Character("Doom Bringer", 35, 8, 100, 35);
            default:
                return new Character("", 0, 0, 0, 0);
        }
    }
}
