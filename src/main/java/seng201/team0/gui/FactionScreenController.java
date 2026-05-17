package seng201.team0.gui;

import seng201.team0.models.Faction;
import seng201.team0.models.GameEnvironment;

public class FactionScreenController extends ScreenController {

    private GameEnvironment gameEnvironment;
    private Faction faction = gameEnvironment.getFaction();

    public FactionScreenController(GameEnvironment gameEnvironment) { super(gameEnvironment); }

    @Override
    protected String getFxmlFile() {
        return "/fxml/faction_screen.fxml";
    }

    @Override
    protected String getName() {
        return "Faction Screen";
    }
}
