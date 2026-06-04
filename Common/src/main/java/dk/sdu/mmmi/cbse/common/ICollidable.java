package dk.sdu.mmmi.cbse.common;

/**
 * An entity that participates in collision detection.
 */
public interface ICollidable extends IEntity {

    /**
     * Returns the current x position.
     *
     * @return the x coordinate
     */
    double getX();

    /**
     * Returns the current y position.
     *
     * @return the y coordinate
     */
    double getY();

    /**
     * Returns the collision radius.
     *
     * @return the radius used for collision checks
     */
    double getRadius();

    /**
     * Returns the x velocity component.
     *
     * @return the x velocity, or zero when not used
     */
    default double getVelocityX() { return 0; }

    /**
     * Returns the y velocity component.
     *
     * @return the y velocity, or zero when not used
     */
    default double getVelocityY() { return 0; }

    /**
     * Updates the x velocity component.
     *
     * @param vx the new x velocity
     */
    default void setVelocityX(double vx) {}

    /**
     * Updates the y velocity component.
     *
     * @param vy the new y velocity
     */
    default void setVelocityY(double vy) {}

    /**
     * Returns the collision mass.
     *
     * @return the mass used by collision resolution
     */
    default double getMass() { return 1.0; }

    /**
     * Returns the collision type of the entity.
     *
     * @return the collision type
     */
    CollisionType getCollisionType();

    /**
     * Handles a collision with another collidable entity.
     *
     * @param other the other collidable entity
     */
    void onCollision(ICollidable other);
}
