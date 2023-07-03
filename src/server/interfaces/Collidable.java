package server.interfaces;


import server.hitboxes.Hitbox;

public interface Collidable {
    void collidesWith(Collidable c);
    Hitbox projectHitBox();

    void collidedWith(Collidable c);
}