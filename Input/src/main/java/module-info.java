/**
 * This module reads keyboard input.
 */
module Input {
    requires Common;
    requires javafx.graphics;

    exports dk.sdu.mmmi.cbse.input;

    provides dk.sdu.mmmi.cbse.common.IInputServiceProvider with dk.sdu.mmmi.cbse.input.InputServiceProvider;
}
