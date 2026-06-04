package dk.sdu.mmmi.cbse.asteroid;

import dk.sdu.mmmi.cbse.common.IAsteroidSpawner;
import dk.sdu.mmmi.cbse.common.IAsteroidSpawnerProvider;
import dk.sdu.mmmi.cbse.common.IGameContext;

public class AsteroidSpawnerProvider implements IAsteroidSpawnerProvider {
    @Override
    public IAsteroidSpawner create(IGameContext context) {
        AsteroidSpawnerService.setContext(context);
        return new AsteroidSpawnerService();
    }
}
