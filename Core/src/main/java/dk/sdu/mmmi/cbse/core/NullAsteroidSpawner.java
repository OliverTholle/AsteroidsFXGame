package dk.sdu.mmmi.cbse.core;
import dk.sdu.mmmi.cbse.common.IGameWorld;
import dk.sdu.mmmi.cbse.common.IGameContext;
import dk.sdu.mmmi.cbse.common.IGamePlugin;
import dk.sdu.mmmi.cbse.common.IUpdatable;

import dk.sdu.mmmi.cbse.common.IAsteroidSpawner;

public class NullAsteroidSpawner implements IAsteroidSpawner {
    @Override
    public void spawnAsteroid(String sizeString, double x, double y) {

    }

    @Override
    public void spawnAsteroid(String sizeString) {

    }
}
