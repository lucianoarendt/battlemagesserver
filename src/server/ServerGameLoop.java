package server;

import server.gameobjects.Forest;
import server.gameobjects.Player;
import server.observers.CollidableObserver;
import server.observers.UpdatableObserver;
import server.gamethreads.FPSLoopThread;
import server.remote.ActionReceiver;
import server.remote.Sender;

import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerGameLoop implements Runnable {
    private final FPSLoopThread gameThread;
    private ActionHandler ahPlayer1 = new ActionHandler();
    private ActionHandler ahPlayer2 = new ActionHandler();
    private final UpdatableObserver updatableObs = new UpdatableObserver();
    private final CollidableObserver collidableObserver = new CollidableObserver();
    private Player p1;
    private Sender sp1;
    private Player p2;
    private Sender sp2;
    public ServerGameLoop(int FPS){
        this.gameThread = new FPSLoopThread(this, FPS);
    }

    public void run(){
        this.p1.handleEvents(ahPlayer1);
        this.p2.handleEvents(ahPlayer2);

        this.collidableObserver.processCollidables();

        this.updatableObs.processUpdatables();

        this.sp1.send();
        this.sp2.send();
    }

    public void startGame(){
        try {
            ServerSocket ss = new ServerSocket(666);

            Socket scp1 = ss.accept();
            System.out.println("Entrou 1");
            ObjectOutputStream oos1 = new ObjectOutputStream(scp1.getOutputStream());
            ObjectInputStream ois1 = new ObjectInputStream(scp1.getInputStream());
            this.p1 = new Player("P1",100, 100);

            Socket scp2 = ss.accept();
            System.out.println("Entrou 2");
            ObjectOutputStream oos2 = new ObjectOutputStream(scp2.getOutputStream());
            ObjectInputStream ois2 = new ObjectInputStream(scp2.getInputStream());
            this.p2 = new Player("P2", 668, 600);

            ActionReceiver arp1 = new ActionReceiver(ahPlayer1, ois1);
            ActionReceiver arp2 = new ActionReceiver(ahPlayer2, ois2);
            arp1.start();
            arp2.start();

            this.sp1 = new Sender(p1, p2, oos1);
            this.sp2 = new Sender(p2, p1, oos2);

            Forest stage = new Forest();
            this.updatableObs.addUpdatable(p1);
            this.updatableObs.addUpdatable(p2);
            this.collidableObserver.addCollidable(stage);
            this.collidableObserver.addCollidable(p1);
            this.collidableObserver.addCollidable(p2);
            this.gameThread.run();

            ss.close();
            oos1.close();
            oos2.close();
            scp1.close();
            scp2.close();
        } catch (IOException | SecurityException | IllegalArgumentException e) {
            System.out.println(System.currentTimeMillis());
            throw new RuntimeException(e);
        }
    }
}
