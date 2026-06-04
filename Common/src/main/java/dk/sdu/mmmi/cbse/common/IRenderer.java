package dk.sdu.mmmi.cbse.common;

/**
 * Renders simple shapes and text for game objects.
 */
public interface IRenderer {

    /**
     * Draws a line segment.
     */
    void drawLine(double x1, double y1, double x2, double y2);

    /**
     * Draws a circle outline.
     */
    void drawCircle(double cx, double cy, double radius);

    /**
     * Draws text using the default renderer color.
     */
    void drawText(double x, double y, String text);

    /**
     * Draws text using the given color.
     */
    void drawText(double x, double y, String text, String color);

    /**
     * Draws centered or non-centered text using the given color.
     */
    void drawText(double x, double y, String text, String color, boolean centered);

    /**
     * Draws a polygon defined by the supplied points.
     */
    void drawPolygon(double[] xPoints, double[] yPoints, int numPoints);

    /**
     * Begins a new rendering frame.
     */
    default void beginFrame() {

    }

    /**
     * Ends the current rendering frame.
     */
    default void endFrame() {

    }
}