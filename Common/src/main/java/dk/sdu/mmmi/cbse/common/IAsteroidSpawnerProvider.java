package dk.sdu.mmmi.cbse.common;

/**
 * Creates asteroid spawner services for the current game context.
 */
public interface IAsteroidSpawnerProvider {

    /**
     * Creates an asteroid spawner for the supplied game context.
     *
     * @param context the game context
     * @return an asteroid spawner instance
     */
    IAsteroidSpawner create(IGameContext context);
}
