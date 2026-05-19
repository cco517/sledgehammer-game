package seng201.team0.models;

import java.util.List;
import java.util.Random;

public class ItemCreator {

    protected final List<String> commonItem = List.of("Basic Stamina", "Basic Perception", "Goggles", "Steel Armour");
    protected final List<String> rareItem = List.of("Good Stamina", "Good Perception");
    protected final List<String> epicItem = List.of("Power Sword");
    protected final List<String> legendaryItem = List.of("Bat of Ruhas");
    private final Random random = new Random();

    public Item createItem(Rarity rarity){
        switch (rarity){
            case Rarity.COMMON:
                return findItem(commonItem.get(random.nextInt(0,commonItem.size())));
            case Rarity.RARE:
                return findItem(rareItem.get(random.nextInt(0,rareItem.size())));
            case Rarity.EPIC:
                return findItem(epicItem.get(random.nextInt(0,epicItem.size())));
            case Rarity.LEGENDARY:
                return findItem(legendaryItem.get(random.nextInt(0,legendaryItem.size())));
            default:
                return findItem("");
        }
    }

    public Item findItem(String name){
        switch (name) {
            case "Basic Stamina":
                return new Item("Basic Stamina", 20, Stat.STAMINA, 20, false);
            case "Basic Perception":
                new Item("Basic Perception", 20, Stat.PERCEPTION, 20, false);
            case "Goggles":
                return new Item("Goggles", 10, Stat.PERCEPTION, 30, true);
            case "Steel Armour":
                return new Item("Steel Armour", 10, Stat.STAMINA, 30, true);
            case "Good Stamina":
                return new Item("Good Stamina", 40, Stat.STAMINA, 40, false);
            case "Good Perception":
                return  new Item("Good Perception", 40, Stat.PERCEPTION, 40, false);
            case "Power Sword":
                return new Item("Power Sword", 50, Stat.STAMINA, 60, true);
            case "Bat of Ruhas":
                return new Item("Bat of Ruhas", 70, Stat.STAMINA, 80, true);
            default:
                return new Item("", 0, Stat.STAMINA, 0, true);
        }
    }
}
