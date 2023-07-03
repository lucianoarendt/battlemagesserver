package server.gameobjects;

import client.settings.Settings;
import remote.ArrowData;
import remote.Direction;
import server.hitboxes.Hitbox;
import server.hitboxes.RectHitbox;
import server.interfaces.Collidable;
import server.interfaces.Damager;
import server.interfaces.Updatable;

public class Arrow extends Entity implements Updatable, Damager {
    private Direction d;
    public Arrow(int x, int y, Direction d){
        this.x = x;
        this.y = y;
        this.d = d;

        if(d == Direction.UP)
            this.speedY = -5;
        if(d == Direction.LEFT)
            this.speedX = -5;
        if(d == Direction.RIGHT)
            this.speedX = 5;
        if(d == Direction.DOWN)
            this.speedY = 5;
    }

    @Override
    public void update() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    public ArrowData getArrowData(){
        return new ArrowData(this.x, this.y, this.d);
    }

    @Override
    public void collidesWith(Collidable c) {
    }

    @Override
    public Hitbox projectHitBox() {
        int w,h;
        if(this.d == Direction.LEFT || d == Direction.RIGHT){
            w = Settings.scale(40);
            h = Settings.scale(14);
        }else{
            h = Settings.scale(40);
            w = Settings.scale(14);
        }

        return new RectHitbox(this.x+this.speedX, this.y+this.speedY, w, h);
    }

    @Override
    public void collidedWith(Collidable c) {
    }

    @Override
    public int getDamage() {
        return 10;
    }
}
