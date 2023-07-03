package server.gameobjects;

import remote.ArrowData;
import remote.PlayerData;
import remote.Direction;
import server.ActionHandler;
import server.hitboxes.Hitbox;
import server.hitboxes.RectHitbox;
import server.interfaces.*;

import java.awt.event.KeyEvent;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Player extends Entity implements Updatable, EventHandler, Collidable {
    private static final int kSkillDelay = 40;
    private final String name;
    private Direction state = Direction.DOWN;
    private int health = 100;
    private double mana = 200;
    private int kSkillStatus = kSkillDelay;
    private final LinkedList<Arrow> arrows = new LinkedList<>();

    private boolean shouldMove = true;

    public Player(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.speedX = 0;
        this.speedY = 0;
    }

    @Override
    public void handleEvents(ActionHandler keyH){
        this.speedX=0;
        this.speedY=0;
        if(keyH.isPressed(KeyEvent.VK_A)){
            speedX -= 3;
            this.state = Direction.LEFT;
        }
        if(keyH.isPressed(KeyEvent.VK_D)){
            speedX += 3;
            this.state = Direction.RIGHT;
        }
        if(keyH.isPressed(KeyEvent.VK_W)){
            speedY -= 3;
            this.state = Direction.UP;
        }
        if(keyH.isPressed(KeyEvent.VK_S)){
            speedY += 3;
            this.state = Direction.DOWN;
        }
        if(keyH.isPressed(KeyEvent.VK_K) && kSkillStatus<=0 && mana >=20){
            kSkillStatus = kSkillDelay;
            throwArrow();
            mana -= 30;
        }
    }
    private void throwArrow(){
        Arrow e = new Arrow(this.x, this.y, this.state);
        this.arrows.add(e);
    }
    @Override
    public void update() {
        if(shouldMove) {
            this.x += this.speedX;
            this.y += this.speedY;
        }
        if(mana < 200) this.mana+=0.35;
        if(kSkillStatus > 0) this.kSkillStatus--;

        this.arrows.forEach(Arrow::update);

        shouldMove = true;
    }

    @Override
    public void collidesWith(Collidable c) {
        RectHitbox ch = (RectHitbox) c.projectHitBox();

        Iterator<Arrow> it = this.arrows.listIterator();
        while(it.hasNext()){
            Arrow a = it.next();
            RectHitbox arrowHB = (RectHitbox) a.projectHitBox();

            boolean hit;
            if(c instanceof Forest) {
                hit = !ch.isInside(arrowHB);
            }
            else hit = arrowHB.collided(ch);
            if(hit){
                System.out.println(c);
                c.collidedWith(a);
                it.remove();
            }
        }
    }

    @Override
    public Hitbox projectHitBox() {
        return new RectHitbox(this.x+this.speedX, this.y+this.speedY, 26, 29);
    }

    @Override
    public void collidedWith(Collidable c) {
        if(c instanceof Tangible) shouldMove = false;
        if(c instanceof Damager) this.health -= ((Damager)c).getDamage();
    }

    public PlayerData getPlayerData(){
        List<ArrowData> list = this.arrows.stream().map(Arrow::getArrowData).toList();

        return new PlayerData(this.name, this.x, this.y, this.state, this.health, (int)this.mana, list);
    }
}
