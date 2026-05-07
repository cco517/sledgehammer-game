package seng201.team0.models;

import java.util.List;
import java.util.Random;

public abstract class Shop {

    protected final GameEnvironment gameEnvironment;
    protected final Random random = new Random();

    protected final List<Item> commonItems;
    protected final List<Item> rareItems;
    protected final List<Item> epicItems;
    protected final List<Item> legendaryItems;

    protected final List<String> characterNames = List.of("Kram", "Caasi", "Nhoj", "Mas",
            "Nazrat", "Luap", "Rotceh", "Semaj", "Ffoj",
            "Nagrom", "Einreb", "Hsoj", "Sirhc", "Ihcalam");

    protected final List<Character> commonCharacters;

    protected final List<Character> rareCharacters;

    protected final List<Character> epicCharacters;

    protected final List<Character> legendaryCharacters;
    //Potentially a builder class required for character and items.


    protected Shop(final GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;
        commonItems = List.of(new Item("Basic Stamina", 20, "Stamina", 20, false, gameEnvironment),
                new Item("Basic Perception", 20, "Perception", 20, false, gameEnvironment),
                new Item("Goggles", 10, "Perception", 30,true, gameEnvironment),
                new Item("Steel Armour", 10, "Stamina", 30, true, gameEnvironment));
        rareItems = List.of(new Item("Good Stamina", 40, "Stamina", 40, false, gameEnvironment),
                new Item("Good Perception", 40, "Perception", 40, false, gameEnvironment));
        epicItems = List.of();
        legendaryItems = List.of();

        commonCharacters = List.of(new Character("Ranger", 2, 6, 30, 30),
                new Character("Infantry", 6, 2, 30, 30));
        rareCharacters = List.of(new Character("Thief", 5, 5, 50, 50));
        epicCharacters = List.of();
        legendaryCharacters = List.of();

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
        switch (rarity) {
            case Rarity.COMMON -> {
                return commonItems.get(random.nextInt());
            }
            case Rarity.RARE -> {
                return rareItems.get(random.nextInt());
            }
            case Rarity.EPIC -> {
                return epicItems.get(random.nextInt());
            }
            case Rarity.LEGENDARY -> {
                return legendaryItems.get(random.nextInt());
            }
            case null -> {
                return null;
            }
        }
    }

    protected Character createCharacter(Rarity rarity) {
        switch (rarity) {
            case Rarity.COMMON -> {
                return commonCharacters.get(random.nextInt());
            }
            case Rarity.RARE -> {
                return rareCharacters.get(random.nextInt());
            }
            case Rarity.EPIC -> {
                return epicCharacters.get(random.nextInt());
            }
            case Rarity.LEGENDARY -> {
                return legendaryCharacters.get(random.nextInt());
            }
            case null -> {
                return null;
            }
        }
    }

    protected Character getCharacter(Rarity rarity) {
        Character character = createCharacter(rarity);
        character.setName(characterNames.get(random.nextInt()));
        return character;
    }


    protected GameEnvironment getGameEnvironment() {return gameEnvironment;}
}
