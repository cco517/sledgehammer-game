package seng201.team0.gui;

import seng201.team0.models.GameEnvironment;

public class MarketScreenController extends ScreenController {



    public MarketScreenController(GameEnvironment gameEnvironment) { super(gameEnvironment); }

    @Override
    protected String getFxmlFile() {
        return "/fxml/market.fxml";
    }

    @Override
    protected String getName() {
        return "Market Screen";
    }



}
