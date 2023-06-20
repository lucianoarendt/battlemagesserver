import core.ActionHandler;
import core.ServerGameLoop;
import core.sendables.Action;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) throws Exception{
        // Conectar os dois sockets

        ActionHandler ah = new ActionHandler();
        ServerGameLoop gameLoop = new ServerGameLoop(ah, 60);
        gameLoop.startGame();

        while(true){
            //le acao do socket
            Action ac = new Action();
            ac.keyCode = 11;
            ac.keyDown = true;

            ah.updateState(ac, 1);
        }
    }
}