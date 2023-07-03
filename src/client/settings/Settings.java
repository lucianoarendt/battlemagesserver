package client.settings;

public class Settings {
    public static final double
            SCALE = 1.5
    ;

    public static int scale(int size) {
        return (int)(size*SCALE);
    }
}
