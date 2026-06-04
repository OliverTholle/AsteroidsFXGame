package dk.sdu.mmmi.cbse.common;

/**
 * Creates renderer instances for the active game context.
 */
public interface IRendererProvider {

    /**
     * Creates a renderer for the supplied context object.
     *
     * @param context the runtime context used by the renderer
     * @return a renderer instance
     */
    IRenderer create(Object context);
} 
