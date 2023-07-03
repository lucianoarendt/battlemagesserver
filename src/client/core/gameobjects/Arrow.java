package client.core.gameobjects;

import client.core.gameobjects.interfaces.Drawable;
import client.imageloaders.ArrowImageLoader;
import client.settings.Settings;
import remote.ArrowData;
import remote.Direction;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Vector;

public class Arrow implements Drawable {
    private static final Vector<BufferedImage> sprites = ArrowImageLoader.loadImages();
    private final int x, y;
    private final Direction d;

    public Arrow(ArrowData ad){
        this.x = ad.x();
        this.y = ad.y();
        this.d = ad.d();
    }
    @Override
    public void draw(Graphics2D g) {
        BufferedImage image = sprites.get(this.d.i);
        int w, h;

        if(this.d == Direction.LEFT || d == Direction.RIGHT){
            w = Settings.scale(40);
            h = Settings.scale(14);
        }else{
            h = Settings.scale(40);
            w = Settings.scale(14);
        }

        g.drawImage(image, this.x, this.y, w, h, null);
    }
}
