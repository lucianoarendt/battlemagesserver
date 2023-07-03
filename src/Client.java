import client.core.gamepanel.BattleMagesPanel;
import client.imageloaders.IconImageLoader;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

public class Client {
    public static void main(String[] args){
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("Battle Mages");
        window.setIconImage(IconImageLoader.loadImage());

        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Type the server IP address: ");
            String ip = br.readLine();
            Socket socket = new Socket(ip, 666);
            BattleMagesPanel gamePanel = new BattleMagesPanel(socket);

            window.add(gamePanel);
            window.pack();

            window.setLocationRelativeTo(null);
            window.setVisible(true);

            gamePanel.startGameThread();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}