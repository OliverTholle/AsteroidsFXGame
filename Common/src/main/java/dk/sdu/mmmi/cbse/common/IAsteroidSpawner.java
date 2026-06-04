package dk.sdu.mmmi.cbse.common;

/**
 * Creates asteroids for the current game world.
 */
public interface IAsteroidSpawner {

    /**
     * Spawns an asteroid of the requested size at the given position.
     *
     * @param sizeString the asteroid size name
     * @param x the spawn x coordinate
     * @param y the spawn y coordinate
     */
    void spawnAsteroid(String sizeString, double x, double y);

    /**
     * Spawns an asteroid of the requested size at a default position.
     *
     * @param sizeString the asteroid size name
     */
    void spawnAsteroid(String sizeString);
}
