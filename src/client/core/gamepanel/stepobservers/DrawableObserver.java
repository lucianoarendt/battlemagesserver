package client.core.gamepanel.stepobservers;

import client.core.gameobjects.interfaces.Drawable;

import java.awt.*;
import java.util.Vector;

public class DrawableObserver {
	
	private final Vector<Drawable> drawables = new Vector<>();
	
	public void processDrawables(Graphics g) {
		this.drawables.forEach(e->e.draw((Graphics2D) g));
	}
	
	public void addDrawable(Drawable d) {
        if (d != null)
            this.drawables.add(d);
    }
}
