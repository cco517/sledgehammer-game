package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CharacterCreator {
    protected final List<String> characterNames = new ArrayList<>(List.of("Kram", "Caasi", "Nhoj", "Mas",
                                                                                    "Nazrat", "Luap", "Rotceh", "Semaj", "Ffoj",
                                                                                    "Nagrom", "Einreb", "Hsoj", "Sirhc", "Ihcalam"));

    protected final List<String> commonCharacters = List.of("Ranger", "Infantry");
    protected final List<String> rareCharacters = List.of("Thief");
    protected final List<String> epicCharacters = List.of("Space Marine Biologist");
    protected final List<String> legendaryCharacters = List.of("Doom Bringer");
    private final Random random = new Random();

    public Character createCharacter(Rarity rarity){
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

    public Character findCharacter(String name){
        switch (name) {
            case "Ranger":
                return new Character("Ranger", 20, 60, 30, 30);
            case "Infantry":
                new Character("Infantry", 60, 20, 30, 30);
            case "Thief":
                return new Character("Thief", 40, 40, 50, 50);
            case "Space Marine Biologist":
                return new Character("Space Marine Biologist", 70, 40, 60, 60);
            case "Doom Bringer":
                return new Character("Doom Bringer", 100, 70, 100, 100);
            default:
                return new Character("", 0, 0, 0, 0);
        }
    }
}
