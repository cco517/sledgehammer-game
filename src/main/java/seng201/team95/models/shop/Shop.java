package seng201.team95.models.shop;

import seng201.team95.models.GameEnvironment;
import seng201.team95.models.Rarity;
import seng201.team95.models.character.Character;
import seng201.team95.models.character.CharacterCreator;
import seng201.team95.models.item.Item;
import seng201.team95.models.item.ItemCreator;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
/**
 * Parent class for creating Shops
 * Hold necessary methods for building various forms of shops
 *
 * @author seng201 team 95
 */
public abstract class Shop {

    protected final GameEnvironment gameEnvironment;
    protected final Random random = new Random();

    ItemCreator itemCreator = new ItemCreator();
    CharacterCreator characterCreator = new CharacterCreator();

    protected final List<String> characterNames = new ArrayList<>(List.of("Kram", "Caasi", "Nhoj", "Wej",
            "Nazrat", "Lapu", "Foxx", "Ridoc", "Ffoj", "Nagrom", "Eeny", "Teefs", "Sirhc", "Bor", "Mayaserena",
            "Garion", "Geldrik", "Pol", "Fike", "Brynn", "Eragon", "Newt", "Rat", "Misty", "Orik", "Kip","Rhiannon",
            "Violet", "Gareth", "Mairi", "Sawyer", "Cardulo", "Grog", "Vex", "Vax", "Keyleth", "Pike", "Percy", "Zerg"));

    /**
     * Creates a shop with the game environment
     *
     * @param gameEnvironment the current state of the game
     */
    public Shop(final GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;
    }

    /**
     * randomly generates a rarity where LEGENDARY is least likely
     * and COMMON is most likely
     *
     * @return Rarity the object sold in shop will have
     */
    protected Rarity getRarity() {
        int i = random.nextInt(0, 20);
        if (i == 0) {
            return Rarity.LEGENDARY;
        } else if (i > 0 && i <= 3) {
            return Rarity.EPIC;
        } else if (i > 3 && i <= 10) {
            return Rarity.RARE;
        } else {
            return Rarity.COMMON;
        }
    }

    protected Item getItem(Rarity rarity) {
        Item item = itemCreator.createItem(rarity);
        item.setRarity(rarity);
        return item;
    }

    /**
     * generates a random character of given rarity
     * and gives them a random name.
     *
     * @param rarity of generated character
     *
     * @return Character the random character generated
     */
    protected seng201.team95.models.character.Character getCharacter(Rarity rarity) {
        Character character = characterCreator.createCharacter(rarity);
        character.setName(characterNames.get(random.nextInt(0, characterNames.size())));
        return character;
    }

    protected GameEnvironment getGameEnvironment() {return gameEnvironment;}
}
