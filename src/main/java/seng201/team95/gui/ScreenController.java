package seng201.team95.gui;

import seng201.team95.models.GameEnvironment;

import java.util.concurrent.locks.ReentrantLock;

/**
 * Parent class of all screen controllers used within this application.
 *
 * Defines behavior for children classes including:
 * - getFxmlFile() which returns the given fxml file.
 * - getName() which returns name of the current screen.
 * - allows for game environment to be accessed by all children.
 * - implements constructor for ScreenController.
 *
 * @author seng201 team 95
 */
public abstract class ScreenController {

    private final GameEnvironment gameEnvironment;

    /**
     * Constructor for all child classes
     * @param gameEnvironment preserves game state between UI screens.
     */
    protected ScreenController(final GameEnvironment gameEnvironment) { this.gameEnvironment = gameEnvironment; }

    protected abstract String getFxmlFile();

    protected abstract String getName();

    protected GameEnvironment getGameEnvironment() { return gameEnvironment; }
}
