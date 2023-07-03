package server.observers;

import java.util.Vector;

import server.interfaces.Updatable;

public class UpdatableObserver {
    private final Vector<Updatable> updatables = new Vector<>();

    public void processUpdatables() {
        this.updatables.forEach(Updatable::update);
    }

    public void addUpdatable(Updatable u){
        if(u!=null)
            this.updatables.add(u);
    }
}