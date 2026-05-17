package seng201.team0.gui;

import seng201.team0.models.GameEnvironment;

import java.util.concurrent.locks.ReentrantLock;

public abstract class ScreenController {

    private final GameEnvironment gameEnvironment;

    protected ScreenController(final GameEnvironment gameEnvironment) { this.gameEnvironment = gameEnvironment; }

    protected abstract String getFxmlFile();

    protected abstract String getName();

    protected GameEnvironment getGameEnvironment() { return gameEnvironment; }
}
