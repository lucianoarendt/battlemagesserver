package server.observers;

import java.util.Vector;

import server.interfaces.Collidable;

public class CollidableObserver {
    private final Vector<Collidable> collidables = new Vector<>();

    public void processCollidables() {
        for (int i=0; i<collidables.size(); i++) {
            Collidable c1 = collidables.get(i);
            for(int j=0; j<collidables.size(); j++) {
                if(j!=i){
                    Collidable c2 = collidables.get(j);
                    c1.collidesWith(c2);
                }
            }
        }
    }

    public void addCollidable(Collidable c) {
        if(c!=null)
            collidables.add(c);
    }
}