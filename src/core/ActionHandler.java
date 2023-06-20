package core;

import core.sendables.Action;

import java.util.Vector;

public class ActionHandler {
    private Vector<Boolean> keysPlayer1 = new Vector<Boolean>();
    private Vector<Boolean> keysPlayer2 = new Vector<Boolean>();

    public synchronized void updateState(Action ac, int player) throws Exception {
        if(player == 1)
            keysPlayer1.set(ac.keyCode, ac.keyDown);
        else if(player == 2)
            keysPlayer2.set(ac.keyCode, ac.keyDown);

        throw new Exception("Player invalido!");
    }
    public synchronized boolean isPressed(int keyCode, int player) throws Exception {
        if(player == 1)
            return keysPlayer1.get(keyCode);
        if(player == 2)
            return keysPlayer2.get(keyCode);

        throw new Exception("Player invalido!");
    }
}
