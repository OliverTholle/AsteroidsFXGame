package dk.sdu.mmmi.cbse.input;

import dk.sdu.mmmi.cbse.common.IInputService;
import dk.sdu.mmmi.cbse.common.IInputServiceProvider;
import javafx.scene.Scene;

public class InputServiceProvider implements IInputServiceProvider {
    
    @Override
    public IInputService create(Object context) {
        Scene scene = (Scene) context;
        return new InputService(scene);
    }
}
