package dk.sdu.mmmi.cbse.render;

import dk.sdu.mmmi.cbse.common.IRendererProvider;
import dk.sdu.mmmi.cbse.common.IRenderer;
import javafx.scene.canvas.GraphicsContext;

public class FxRendererProvider implements IRendererProvider {
    @Override
    public IRenderer create(Object context) {
        GraphicsContext gc = (GraphicsContext) context;
        return new FxRenderer(gc);
    }
}
