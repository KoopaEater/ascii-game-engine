package actor.ascii.composite;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class EmptyColorMap implements MutableColorMap {
    Map<Character, Color> colorMap;
    public EmptyColorMap() {
        colorMap = new HashMap<>();
    }

    @Override
    public Color getColor(char symbol) {
        return colorMap.get(symbol);
    }

    @Override
    public void addMapping(char symbol, Color color) {
        colorMap.put(symbol, color);
    }
}
