package client.core.gamepanel;

import client.core.gamepanel.stepobservers.DrawableObserver;
import client.core.keyhandler.KeyHandler;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.net.Socket;

public class GamePanel extends JPanel{
    private DrawableObserver drawableObs;
    public GamePanel(int width, int height, Socket socket) throws IOException {
        this.setPreferredSize(new Dimension(width,height));
        this.setBackground(Color.BLACK);
        this.addKeyListener(new KeyHandler(socket));
        this.setDoubleBuffered(true);
        this.setFocusable(true);
    }
    protected void setDrawableObs(DrawableObserver d) {
        this.drawableObs = d;
    }

    private String winner;
    public void setWinner(String winner){
        this.winner = winner;
    }
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        this.drawableObs.processDrawables(g);

        if(winner != null){
            Graphics2D g2 = (Graphics2D) g;

            g.setColor(Color.WHITE);
            g.setFont(new Font("Purisa", Font.PLAIN, 50));
            g.drawString(this.winner+" is the Winner", 200 , 320);
        }
        g.dispose();
    }
}