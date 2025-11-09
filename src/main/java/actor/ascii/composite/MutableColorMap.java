package actor.ascii.composite;

import java.awt.*;

public interface MutableColorMap extends ColorMap {
    void addMapping(char symbol, Color color);
}
