package remote;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

public record PlayerData(String name, int x, int y, Direction state, int health, int mana, List<ArrowData> arrows) implements Serializable {
    @Serial
    private static final long serialVersionUID = -1649128737896788952L;

}
