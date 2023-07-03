import server.ServerGameLoop;

import java.io.IOException;

public class Server {
    public static void main(String[] args) throws IOException {

        ServerGameLoop gameLoop = new ServerGameLoop(60);
        gameLoop.startGame();

    }
}