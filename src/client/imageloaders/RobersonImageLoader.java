package client.imageloaders;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Vector;

public class RobersonImageLoader {
    public static Vector<BufferedImage> loadImages(){
        Vector<BufferedImage> ret = new Vector<>(4);
        try {
            for (int i = 0; i < 4; i++) {
                BufferedImage image = ImageIO.read(RobersonImageLoader.class.getResourceAsStream("../res/player/Roberson_" +i+".png"));
                ret.add(image);
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }
        return ret;
    }
}
