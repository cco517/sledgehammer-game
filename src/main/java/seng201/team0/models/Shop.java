package seng201.team0.models;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Shop {

    protected final GameEnvironment gameEnvironment;
    protected final Random random = new Random();

    ItemCreator itemCreator = new ItemCreator();
    CharacterCreator characterCreator = new CharacterCreator();

    protected final List<String> characterNames = new ArrayList<>(List.of("Kram", "Caasi", "Nhoj", "Mas",
            "Nazrat", "Luap", "Rotceh", "Semaj", "Ffoj",
            "Nagrom", "Einreb", "Hsoj", "Sirhc", "Ihcalam"));

    //Potentially a builder class required for character and items.


    public Shop(final GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;
    }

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
        return itemCreator.createItem(rarity);
    }

    protected Character getCharacter(Rarity rarity) {
        Character character = characterCreator.createCharacter(rarity);
        character.setName(characterNames.get(random.nextInt(0, characterNames.size())));
        return character;
    }


    protected GameEnvironment getGameEnvironment() {return gameEnvironment;}
}
