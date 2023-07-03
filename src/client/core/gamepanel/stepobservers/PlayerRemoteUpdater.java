package client.core.gamepanel.stepobservers;

import client.core.gameobjects.Player;
import remote.PlayerData;

import java.io.IOException;
import java.io.ObjectInputStream;

public class PlayerRemoteUpdater {
    private final Player p1;
    private final Player p2;
    private final ObjectInputStream ois;

    public PlayerRemoteUpdater(Player p1, Player p2, ObjectInputStream ois) {
        this.p1 = p1;
        this.p2 = p2;
        this.ois = ois;
    }
    public void remoteUpdate() throws IOException, ClassNotFoundException {
        PlayerData dp1 = (PlayerData) this.ois.readObject();
        PlayerData dp2 = (PlayerData) this.ois.readObject();

        p1.update(dp1);
        p2.update(dp2);
    }
}
