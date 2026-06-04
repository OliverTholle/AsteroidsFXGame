/**
 * This module handles the asteroids in the game.
 */
module Asteroid {
    requires Common;
    provides dk.sdu.mmmi.cbse.common.IGamePlugin with dk.sdu.mmmi.cbse.asteroid.Asteroid;
    provides dk.sdu.mmmi.cbse.common.IAsteroidSpawnerProvider with dk.sdu.mmmi.cbse.asteroid.AsteroidSpawnerProvider;
}
