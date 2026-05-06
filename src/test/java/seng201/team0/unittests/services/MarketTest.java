package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.*;
import seng201.team0.models.Character;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MarketTest {

    private Market testMarket;
    private GameEnvironment gameEnvironment;
    private Faction testFaction = new Faction("test");

    @BeforeEach
    void setUpMarketTest() {
        gameEnvironment = new GameEnvironment(testFaction);
        testMarket = new Market(gameEnvironment);
    }

    @Test
    void
}
