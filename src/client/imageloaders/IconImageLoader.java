package client.imageloaders;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class IconImageLoader {
	public static BufferedImage loadImage(){
        BufferedImage ret = null;
        try {
            ret = ImageIO.read(IconImageLoader.class.getResourceAsStream("../res/icon/icon.png"));
        }
        catch (IOException e){
            e.printStackTrace();
        }
        return ret;
    }
}
