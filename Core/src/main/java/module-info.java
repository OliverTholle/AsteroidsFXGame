/**
 * This is the main part of the game that runs the loop and connects everything.
 */
module Core {
    requires transitive javafx.graphics;

    requires Common;
    requires spring.context;
    requires spring.beans;
    requires spring.web;
    requires spring.core;
    requires com.fasterxml.jackson.databind;

    uses dk.sdu.mmmi.cbse.common.IRendererProvider;
    uses dk.sdu.mmmi.cbse.common.IInputServiceProvider;
    uses dk.sdu.mmmi.cbse.common.IGamePlugin;
    uses dk.sdu.mmmi.cbse.common.IBulletSpawner;
    uses dk.sdu.mmmi.cbse.common.IAsteroidSpawnerProvider;

    exports dk.sdu.mmmi.cbse.main;
    opens dk.sdu.mmmi.cbse.main to javafx.graphics, spring.core, spring.beans, spring.context, spring.test;
}
