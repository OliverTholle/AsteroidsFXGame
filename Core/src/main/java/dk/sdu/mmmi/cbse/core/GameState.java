package dk.sdu.mmmi.cbse.core;
import dk.sdu.mmmi.cbse.common.IGameWorld;
import dk.sdu.mmmi.cbse.common.IGameContext;
import dk.sdu.mmmi.cbse.common.IGamePlugin;
import dk.sdu.mmmi.cbse.common.IUpdatable;

public enum GameState {
    MENU,
    READY,
    PLAYING,
    PAUSED,
    GAME_OVER
}
