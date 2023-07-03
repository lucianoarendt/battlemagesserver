package client.core.gameobjects;

import client.core.gameobjects.interfaces.Drawable;
import client.imageloaders.RobersonImageLoader;
import remote.PlayerData;
import client.settings.Settings;
import remote.Direction;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class Player implements Drawable {
    private static final Vector<BufferedImage> sprites = RobersonImageLoader.loadImages();
    private Direction state = Direction.DOWN;
    private String name = "";
    private int x = 100;
    private int y = 100;
    private int health=100;
    private int mana=200;
    private List<Arrow> arrows = new LinkedList<>();
    @Override
    public void draw(Graphics2D g) {
        BufferedImage image = sprites.get(this.state.i);

        drawLife(g);
        drawMana(g);
        drawName(g);
        g.drawImage(image, this.x, this.y, Settings.scale(26), Settings.scale(29), null);
        this.arrows.forEach(a -> a.draw(g));
    }

    private void drawLife(Graphics2D g){
        g.setColor(Color.RED);
        g.fillRect(this.x-2, this.y+50, (int)((Settings.scale(26)+4)*(this.health/100.0)), 6);
    }

    private void drawMana(Graphics2D g){
        g.setColor(Color.BLUE);
        g.fillRect(this.x-2, this.y+60, (int)((Settings.scale(26)+4)*(this.mana/200.0)), 6);
    }

    private void drawName(Graphics2D g){
        g.setColor(Color.WHITE);
        g.setFont(new Font("Purisa", Font.PLAIN, 12));
        g.drawString(this.name, this.x+10, this.y-10);
    }

    public int getHealth(){
        return this.health;
    }

    public String getName(){
        return this.name;
    }

    public void update(PlayerData pd){
        this.name = pd.name();
        this.x = pd.x();
        this.y = pd.y();
        this.health = pd.health();
        this.mana = pd.mana();
        this.state = pd.state();
        this.arrows = pd.arrows().stream().map(Arrow::new).toList();
    }
}
