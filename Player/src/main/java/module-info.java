/**
 * This module is for the player's ship.
 */
module Player {
    requires Common;

    uses dk.sdu.mmmi.cbse.common.IBulletSpawner;

    provides dk.sdu.mmmi.cbse.common.IGamePlugin with dk.sdu.mmmi.cbse.player.Player;
}
