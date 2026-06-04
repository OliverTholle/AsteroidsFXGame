package dk.sdu.mmmi.cbse.bullet;

import dk.sdu.mmmi.cbse.common.IGameContext;
import dk.sdu.mmmi.cbse.common.IGamePlugin;

public class Bullet implements IGamePlugin {
    @Override
    public void start(IGameContext context) {
        BulletSpawnerService.setContext(context);
        System.out.println("Bullet plugin started");
    }

    @Override
    public void stop(IGameContext context) {
        BulletSpawnerService.setContext(null);
        System.out.println("Bullet plugin stopping!");
    }
}
