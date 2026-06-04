/**
 * This module checks if things hit each other.
 */
module Collision {
    requires Common;

    provides dk.sdu.mmmi.cbse.common.IGamePlugin with dk.sdu.mmmi.cbse.collision.Collision;
}
