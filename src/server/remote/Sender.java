package server.remote;

import server.gameobjects.Player;

import java.io.IOException;
import java.io.ObjectOutputStream;

public class Sender {
    private final Player p1;
    private final Player p2;
    private final ObjectOutputStream oos;

    public Sender(Player p1, Player p2, ObjectOutputStream oos){
        this.p1 = p1;
        this.p2 = p2;
        this.oos = oos;
    }
    public void send() {
        try {
            oos.writeObject(p1.getPlayerData());
            oos.writeObject(p2.getPlayerData());
        } catch (IOException e) {
            System.out.println(System.currentTimeMillis());
            throw new RuntimeException(e);
        }
    }
}
