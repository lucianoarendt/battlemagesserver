package client.core.gamepanel;

import client.core.gameobjects.Player;
import client.core.gameobjects.stage.Forest;
import client.core.gameobjects.stage.Stage;
import client.settings.Settings;

import java.io.IOException;
import java.net.Socket;

public class BattleMagesPanel extends GamePanel{
    private static final int SIZE_V = Settings.scale(480);
    private static final int SIZE_H = Settings.scale(512);
    private final GameLoop gl = new GameLoop();
    public BattleMagesPanel(Socket socket) throws IOException {
        super(SIZE_H, SIZE_V, socket);
        gl.attachGamePanel(this);
        gl.attachRemoteUpdatables(socket, p1, p2);
        this.addDrawables();
    }
    private final Stage stage = new Forest();
    private Player p1 = new Player();
    private Player p2 = new Player();
    private void addDrawables(){
        gl.addDrawable(stage);
        gl.addDrawable(p1);
        gl.addDrawable(p2);
    }
    public void startGameThread(){
        this.gl.start();
    }
}