package core.observers;

import java.util.Vector;

import core.interfaces.Collidable;

public class CollidableObserver {
    private final Vector<Collidable> collidables = new Vector<>();

    public void processCollidables() {
        collidables.forEach(c1->{
            collidables.forEach(c1::collidesWith);
        });
    }

    public void addCollidable(Collidable c) {
        if(c!=null)
            collidables.add(c);
    }
}