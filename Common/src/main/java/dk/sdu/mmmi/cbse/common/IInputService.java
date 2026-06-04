package dk.sdu.mmmi.cbse.common;

/**
 * Reads player input state for the current frame.
 */
public interface IInputService {

    /**
     * Checks whether the given key is currently held down.
     *
     * @param key the key to inspect
     * @return true when the key is down
     */
    boolean isDown(Key key);

    /**
     * Checks whether the given key was pressed since the last frame.
     *
     * @param key the key to inspect
     * @return true when the key was pressed
     */
    boolean wasPressed(Key key);

    /**
     * Clears any one-frame pressed state.
     */
    void clearPressed();

    /**
     * Prepares the input service for a new frame.
     */
    default void beginFrame() {}
}