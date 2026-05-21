package seng201.team95.models.item;

import seng201.team95.models.Rarity;
import seng201.team95.models.Stat;

import java.util.List;
import java.util.Random;

/**
 * ItemCreator is responsible for generating Item objects based on rarity.
 *
 * It acts as a pseudo builder pattern that randomly selects an item from a rarity pool
 * and creates the corresponding Item with predefined stats.
 *
 * Items can modify different stats and may or may not be equippable.
 *
 * @author seng201 team 95
 */
public class ItemCreator {

    protected final List<String> commonItem = List.of("Basic Stamina", "Basic Perception", "Goggles", "Steel Armour");
    protected final List<String> rareItem = List.of("Good Stamina", "Good Perception");
    protected final List<String> epicItem = List.of("Power Sword", "Knowledge Orb");
    protected final List<String> legendaryItem = List.of("Plasma Cannon");
    private final Random random = new Random();

    /**
     * Creates a random item from the given rarity tier.
     *
     * @param rarity rarity enum to generate the item from
     *
     * @return a new created Item matching the selected rarity
     */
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

    /**
     * Finds and creates an Item based on its name.
     *
     * This method acts as a table for item configurations.
     *
     * @param name name of the item to create
     * @return the matching Item, or a default empty Item if unknown
     */
    public Item findItem(String name){
        switch (name) {
            case "Basic Stamina":
                return new Item("Basic Stamina", 10, Stat.STAMINA, 3, false);
            case "Basic Perception":
                new Item("Basic Perception", 10, Stat.PERCEPTION, 8, false);
            case "Goggles":
                return new Item("Goggles", 20, Stat.PERCEPTION, 2, true);
            case "Steel Armour":
                return new Item("Steel Armour", 20, Stat.STAMINA, 5, true);
            case "Good Stamina":
                return new Item("Good Stamina", 40, Stat.STAMINA, 15, false);
            case "Good Perception":
                return  new Item("Good Perception", 40, Stat.PERCEPTION, 5, false);
            case "Power Sword":
                return new Item("Power Sword", 50, Stat.STAMINA, 12, true);
            case "Knowledge Orb":
                return new Item("Knowledge Orb", 55, Stat.PERCEPTION, 10, true);
            case "Plasma Cannon":
                return new Item("Plasma Cannon", 70, Stat.STAMINA, 20, true);
            default:
                return new Item("", 0, Stat.STAMINA, 0, true);
        }
    }
}
