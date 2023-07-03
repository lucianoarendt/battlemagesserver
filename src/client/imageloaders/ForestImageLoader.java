package client.imageloaders;


import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class ForestImageLoader {
    public static BufferedImage loadImage(){
        BufferedImage ret = null;
        try {
            ret = ImageIO.read(ForestImageLoader.class.getResourceAsStream("../res/stage/fundo.png"));
        }
        catch (IOException e){
            e.printStackTrace();
        }
        return ret;
    }
}
