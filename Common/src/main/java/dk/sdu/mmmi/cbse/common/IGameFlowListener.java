package dk.sdu.mmmi.cbse.common;

/**
 * Receives game flow events such as wave changes, scoring, and player death.
 */
public interface IGameFlowListener {

    /**
     * Notifies that an asteroid was destroyed.
     *
     * @param points score awarded for the destruction
     */
    void onAsteroidDestroyed(int points);

    /**
     * Notifies that new asteroids have been spawned.
     *
     * @param count number of asteroids spawned
     */
    void onAsteroidsSpawned(int count);

    /**
     * Notifies that the player has died.
     */
    void onPlayerDeath();

    /**
     * Signals that a new wave has started.
     */
    void onWaveStart();

    /**
     * Checks whether the current wave is active.
     *
     * @return true when the wave is active
     */
    boolean isWaveActive();

    /**
     * Notifies that an enemy has been destroyed.
     *
     * @param points score awarded for the destruction
     */
    void onEnemyDestroyed(int points);

    /**
     * Returns the current wave level.
     *
     * @return the current level
     */
    int getLevel();
}
