package dk.sdu.mmmi.cbse.common;

import java.util.Collection;

/**
 * Gives access to the services that game code needs while running.
 */
public interface IGameContext {
    /**
     * Returns the active game world.
     *
     * @return the game world
     */
    IGameWorld getWorld();

    /**
     * Returns the active renderer.
     *
     * @return the renderer
     */
    IRenderer getRenderer();

    /**
     * Returns the current input service.
     *
     * @return the input service
     */
    IInputService getInput();

    /**
     * Returns the game flow listener.
     *
     * @return the flow listener
     */
    IGameFlowListener getGameFlowListener();

    /**
     * Returns the asteroid spawner service.
     *
     * @return the asteroid spawner
     */
    IAsteroidSpawner getAsteroidSpawner();

    /**
     * Returns all available bullet spawners.
     *
     * @return the bullet spawners
     */
    Collection<? extends IBulletSpawner> getBulletSpawners();
}
