/**
 * This module handles bullets and how they are spawned.
 */
module Bullet {
    requires Common;

    provides dk.sdu.mmmi.cbse.common.IGamePlugin with dk.sdu.mmmi.cbse.bullet.Bullet;
    provides dk.sdu.mmmi.cbse.common.IBulletSpawner with dk.sdu.mmmi.cbse.bullet.BulletSpawnerService;
}
