package dk.sdu.mmmi.cbse.common;

/**
 * Creates input service instances for the current runtime context.
 */
public interface IInputServiceProvider {

    /**
     * Creates an input service for the supplied context object.
     *
     * @param context the runtime context used by the input service
     * @return an input service instance
     */
    IInputService create(Object context);
}
