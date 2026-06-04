package dk.sdu.mmmi.cbse.common;

/**
 * Something that can render itself through a game renderer.
 */
public interface IDrawable {

    /**
     * Draws the object using the supplied renderer.
     *
     * @param renderer the renderer to draw with
     */
    void draw(IRenderer renderer);
}