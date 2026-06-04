package dk.sdu.mmmi.cbse.common;

/**
 * Creates bullets for a firing entity.
 */
public interface IBulletSpawner {

    /**
     * Spawns a bullet using the supplied position, direction, and velocity.
     *
     * @param x the spawn x coordinate
     * @param y the spawn y coordinate
     * @param angle the bullet angle in degrees or radians, depending on the implementation
     * @param velocityX the x velocity component
     * @param velocityY the y velocity component
     * @param entity the entity that requested the spawn
     */
    void spawnBullet(double x, double y, double angle, double velocityX, double velocityY, IEntity entity);
}
