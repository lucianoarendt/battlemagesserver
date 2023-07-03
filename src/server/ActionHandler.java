package server;

import remote.Action;

import java.awt.event.KeyEvent;

public class ActionHandler {
    private final boolean[] keys = new boolean[90];

    public ActionHandler(){
        keys[KeyEvent.VK_A]= false;
        keys[KeyEvent.VK_S]= false;
        keys[KeyEvent.VK_D]= false;
        keys[KeyEvent.VK_W]= false;
        keys[KeyEvent.VK_K]= false;
    }
    public synchronized void updateState(Action ac) {
        keys[ac.keyCode] = ac.keyDown;
    }
    public synchronized boolean isPressed(int keyCode) {
        return keys[keyCode];
    }
}
