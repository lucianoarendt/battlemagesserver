package remote;

import java.io.Serial;
import java.io.Serializable;

public class Action implements Serializable {
    @Serial
    private static final long serialVersionUID = 2383999176005394637L;
    public int keyCode;
    public boolean keyDown;

    public Action(int k, boolean kd){
        this.keyCode = k;
        this.keyDown = kd;
    }
}
