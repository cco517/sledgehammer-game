package seng201.team0.models;

import java.util.Random;

public abstract class Shop {

    protected final GameEnvironment gameEnvironment;
    protected final Random random = new Random();

    protected Shop(final GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;
    }

    private void buy(Object o) {}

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

    protected GameEnvironment getGameEnvironment() {return gameEnvironment;}
}
