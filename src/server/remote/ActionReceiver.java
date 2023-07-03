package server.remote;

import remote.Action;
import server.ActionHandler;

import java.io.*;
import java.net.Socket;

public class ActionReceiver extends Thread{
    private final ActionHandler ah;
    private final ObjectInputStream ois;
    boolean dead = true;
    public ActionReceiver(ActionHandler ah, ObjectInputStream ois){
        this.ah = ah;
        this.ois = ois;
    }

    public void run(){
        this.dead = false;
        try {
            Action ac = (Action) ois.readObject();
            while(ac.keyCode!=666 && !this.dead){
                ah.updateState(ac);
                ac = (Action) ois.readObject();
            }
            this.dead = true;
        } catch (Exception e) {
            this.dead = true;
        }
    }

    public boolean isDead(){
        return this.dead;
    }

    public void kill(){
        this.dead = true;
    }

}
