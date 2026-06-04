/**
 * This module draws everything on the screen using JavaFX.
 */
module Render {
    requires transitive Common;
    requires transitive javafx.graphics;
    
    exports dk.sdu.mmmi.cbse.render;

    provides dk.sdu.mmmi.cbse.common.IRendererProvider with dk.sdu.mmmi.cbse.render.FxRendererProvider;
}
