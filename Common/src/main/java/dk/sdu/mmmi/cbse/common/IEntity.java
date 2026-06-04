package dk.sdu.mmmi.cbse.common;

/**
 * Base contract for all entities that live in the game world.
 */
public interface IEntity extends IUpdatable, IDrawable {
    /**
     * Returns the owning entity when this entity is part of a hierarchy.
     *
     * @return the owner
     */
    default IEntity getOwner() {
        return this;
    }
}
