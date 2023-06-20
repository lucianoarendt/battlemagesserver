package core;

import core.observers.CollidableObserver;
import core.observers.UpdatableObserver;
import core.gamethreads.FPSLoopThread;
import core.sendables.Action;

public class ServerGameLoop implements Runnable {
    private FPSLoopThread gameThread;
    private ActionHandler actionHandler;
    private final UpdatableObserver updatableObs = new UpdatableObserver();
    private final CollidableObserver collidableObserver = new CollidableObserver();

    public ServerGameLoop(ActionHandler ah, int FPS){
        this.gameThread = new FPSLoopThread(this, FPS);
        this.actionHandler = ah;
    }

    public void run(){
        //lida com acoes

        //colisoes
        //atualizar
        //enviar
    }

    public void startGame(){
        this.gameThread.start();
    }

}
