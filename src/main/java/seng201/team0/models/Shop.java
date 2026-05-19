package seng201.team0.models;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Shop {

    protected final GameEnvironment gameEnvironment;
    protected final Random random = new Random();

    protected final List<Item> commonItems;
    protected final List<Item> rareItems;
    protected final List<Item> epicItems;
    protected final List<Item> legendaryItems;

    CharacterCreator characterCreator = new CharacterCreator();

    protected final List<String> characterNames = new ArrayList<>(List.of("Kram", "Caasi", "Nhoj", "Mas",
            "Nazrat", "Luap", "Rotceh", "Semaj", "Ffoj",
            "Nagrom", "Einreb", "Hsoj", "Sirhc", "Ihcalam"));

    //Potentially a builder class required for character and items.


    public Shop(final GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;
        commonItems = List.of(new Item("Basic Stamina", 20, Stat.STAMINA, 20, false),
                new Item("Basic Perception", 20, Stat.PERCEPTION, 20, false),
                new Item("Goggles", 10, Stat.PERCEPTION, 30, true),
                new Item("Steel Armour", 10, Stat.STAMINA, 30, true));
        rareItems = List.of(new Item("Good Stamina", 40, Stat.STAMINA, 40, false),
                new Item("Good Perception", 40, Stat.PERCEPTION, 40, false));
        epicItems = List.of(new Item("Power Sword", 50, Stat.STAMINA, 60, true));
        legendaryItems = List.of(new Item("Bat of Ruhas", 70, Stat.STAMINA, 80, true));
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
                return commonItems.get(random.nextInt(0, commonItems.size()));
            }
            case Rarity.RARE -> {
                return rareItems.get(random.nextInt(0, rareItems.size()));
            }
            case Rarity.EPIC -> {
                return epicItems.get(random.nextInt(0, epicItems.size()));
            }
            case Rarity.LEGENDARY -> {
                return legendaryItems.get(random.nextInt(0, legendaryItems.size()));
            }
            case null -> {
                return null;
            }
        }
    }

    protected Character getCharacter(Rarity rarity) {
        Character character = characterCreator.createCharacter(rarity);
        character.setName(characterNames.get(random.nextInt(0, characterNames.size())));
        return character;
    }


    protected GameEnvironment getGameEnvironment() {return gameEnvironment;}
}
