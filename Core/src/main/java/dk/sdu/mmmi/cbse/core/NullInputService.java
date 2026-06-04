package dk.sdu.mmmi.cbse.core;
import dk.sdu.mmmi.cbse.common.IGameWorld;
import dk.sdu.mmmi.cbse.common.IGameContext;
import dk.sdu.mmmi.cbse.common.IGamePlugin;
import dk.sdu.mmmi.cbse.common.IUpdatable;

import dk.sdu.mmmi.cbse.common.IInputService;
import dk.sdu.mmmi.cbse.common.Key;

public class NullInputService implements IInputService {
    @Override public boolean isDown(Key key) { return false; }
    @Override public boolean wasPressed(Key key) { return false; }
    @Override public void clearPressed() { }
}
