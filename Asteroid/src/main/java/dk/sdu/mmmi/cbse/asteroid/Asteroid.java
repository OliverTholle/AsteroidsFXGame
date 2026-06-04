package dk.sdu.mmmi.cbse.asteroid;

import dk.sdu.mmmi.cbse.common.IGameContext;
import dk.sdu.mmmi.cbse.common.IGamePlugin;

public class Asteroid implements IGamePlugin {

    @Override
    public void start(IGameContext context) {
        AsteroidSpawnerService.setContext(context);
        System.out.println("Asteroid plugin started");
    }

    @Override
    public void stop(IGameContext context) {
        AsteroidSpawnerService.setContext(null);
        System.out.println("Asteroid plugin stopping!");
    }
}
