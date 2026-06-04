/**
 * This module is for the enemy ships.
 */
module Enemy {
    requires Common;

    uses dk.sdu.mmmi.cbse.common.IBulletSpawner;

    provides dk.sdu.mmmi.cbse.common.IGamePlugin with dk.sdu.mmmi.cbse.enemy.EnemyPlugin;
}
