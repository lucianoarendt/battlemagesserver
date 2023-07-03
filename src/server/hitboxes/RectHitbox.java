package server.hitboxes;

public class RectHitbox implements Hitbox{
    private int posX,  posY;
    private int height,  width;
    public RectHitbox(int posX, int posY, int width, int height){
        this.posX = posX;
        this.posY = posY;
        this.height = height;
        this.width = width;
    }
    public boolean isInside(Hitbox h){
        if(h instanceof RectHitbox)
            return this.isInside((RectHitbox) h);

        return false;
    }

    private boolean isInside(RectHitbox h){
        return (
                h.posX > this.posX && h.posX+h.width < this.posX+this.width
                && h.posY > this.posY && h.posY+h.height <this.posY+this.height
        );
    }

    public boolean collided(Hitbox h){
        if(h instanceof RectHitbox)
            return this.collided((RectHitbox) h);

        return false;
    }
    private boolean collided(RectHitbox h){
        return (
                this.posX < h.posX + h.width &&
                this.posX + this.width > h.posX &&
                this.posY < h.posY + h.height &&
                this.height + this.posY > h.posY
        );
    }
}
