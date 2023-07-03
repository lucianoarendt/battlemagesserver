package client.core.gamepanel;
import client.core.gameobjects.Player;
import client.core.gameobjects.interfaces.Drawable;
import client.core.gamepanel.stepobservers.DrawableObserver;
import client.core.gamepanel.stepobservers.PlayerRemoteUpdater;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.Socket;

public class GameLoop extends Thread{
    private final DrawableObserver drawableObs = new DrawableObserver();
    private PlayerRemoteUpdater playerRemoteUpdater;
    private GamePanel target;
    private Player p1;
    private Player p2;
    public void attachGamePanel(GamePanel gameP){
        this.target = gameP;
        this.target.setDrawableObs(this.drawableObs);
    }

    public void attachRemoteUpdatables(Socket s, Player p1, Player p2){
        try {
            this.p1 = p1;
            this.p2 = p2;
            ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
            this.playerRemoteUpdater = new PlayerRemoteUpdater(p1, p2, ois);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void addDrawable(Drawable d) {
        this.drawableObs.addDrawable(d);
    }

    public void run(){
        if(this.target == null)
            throw new RuntimeException("You should attach a GamePanel to the GameLoop before running the game thread");
        if(this.playerRemoteUpdater == null)
            throw new RuntimeException("You should attach a valid Socket to the GameLoop before running the game thread");

        try {
            do{
                this.playerRemoteUpdater.remoteUpdate();
                this.target.repaint();
            } while (p1.getHealth() >= 0 && p2.getHealth() >= 0);

            if(p1.getHealth() < 0){
                this.target.setWinner(p2.getName());
            }else{
                this.target.setWinner(p1.getName());
            }
        }catch(Exception ex){
            System.out.println(System.currentTimeMillis());
            ex.printStackTrace();
        }
    }
}