package dk.sdu.mmmi.cbse.asteroid;
import dk.sdu.mmmi.cbse.common.IGameWorld;
import dk.sdu.mmmi.cbse.common.IGameContext;
import dk.sdu.mmmi.cbse.common.IGamePlugin;
import dk.sdu.mmmi.cbse.common.IUpdatable;

public enum AsteroidSize {
    SMALL(11, 80, 85, 135, null),
    MEDIUM(22, 50, 55, 90, SMALL),
    LARGE(33, 20, 25, 45, MEDIUM);

    private final double radius;
    private final int points;
    private final double minSpeed;
    private final double maxSpeed;
    private final AsteroidSize nextSize;

    AsteroidSize(double radius, int points, double maxSpeed, double minSpeed, AsteroidSize nextSize) {
        this.radius = radius;
        this.points = points;
        this.maxSpeed = maxSpeed;
        this.minSpeed = minSpeed;
        this.nextSize = nextSize;
    }

    public double getRadius() {
        return radius;
    }

        public int getPoints() {
        return points;
    }

        public double getMaxSpeed() {
        return maxSpeed;
    }

    public double getMinSpeed() {
        return minSpeed;
    }

    public AsteroidSize getNextSize() {
        return nextSize;
    }

    public boolean canSplit() {
        return nextSize != null;
    }

    public double randomSpeed(double randomValue0to1) {
        return minSpeed + (maxSpeed - minSpeed) * randomValue0to1;
    }
}
