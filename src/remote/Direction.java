package remote;

public enum Direction {
    UP(3),DOWN(2),LEFT(1),RIGHT(0);
    public final int i;
    Direction(int i) {
        this.i=i;
    }
}
