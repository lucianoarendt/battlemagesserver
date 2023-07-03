package client.core.keyhandler;

import remote.Action;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Vector;

public class KeyHandler implements KeyListener {
    private Vector<Integer> usableKeys = new Vector<>();
    private final ObjectOutputStream oos;
    public KeyHandler(Socket socket) throws IOException {
        this.oos = new ObjectOutputStream(socket.getOutputStream());
        usableKeys.add(65);
        usableKeys.add(68);
        usableKeys.add(87);
        usableKeys.add(83);
        usableKeys.add(75);
    }
    @Override
    public void keyTyped(KeyEvent e) {
    }
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        Action ac = new Action(code, true);
        if(usableKeys.contains(code))
            sendAction(ac);
    }
    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        Action ac = new Action(code, false);
        if(usableKeys.contains(code))
            sendAction(ac);
    }

    private void sendAction(Action ac){
        try {
            oos.writeObject(ac);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
