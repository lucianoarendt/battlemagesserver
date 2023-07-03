package server.gameobjects;

import server.hitboxes.Hitbox;
import server.hitboxes.RectHitbox;
import server.interfaces.Collidable;
import server.interfaces.Tangible;
import server.settings.Settings;

public class Forest implements Tangible {
    private static final int WIDTH = Settings.scale(512); //768
    private static final int HEIGHT = Settings.scale(480); //720
    private final RectHitbox hitbox = new RectHitbox(40,25, WIDTH-100, HEIGHT-90);
    @Override
    public void collidesWith(Collidable c) {
        Hitbox h = c.projectHitBox();
        if(!this.hitbox.isInside(h)){
            c.collidedWith(this);
        }
    }
    @Override
    public Hitbox projectHitBox() {
        return this.hitbox;
    }

    @Override
    public void collidedWith(Collidable c) {

    }
}
