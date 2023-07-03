package client.core.gameobjects.stage;

import client.imageloaders.ForestImageLoader;
import client.settings.Settings;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Forest implements Stage{
    private static final int WIDTH = Settings.scale(512);
    private static final int HEIGHT = Settings.scale(480);
    private static final BufferedImage sprite = ForestImageLoader.loadImage();
    @Override
    public void draw(Graphics2D g) {
        g.drawImage(sprite, 0, 0, WIDTH, HEIGHT, null);
    }
}
