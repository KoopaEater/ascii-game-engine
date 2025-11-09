package actor.ascii.rectangle;

import actor.ascii.composite.ColorMap;

import java.awt.*;

public interface MutableRectangleAsciiActor extends RectangleAsciiActor {
    void setBackground(Color color);
    void setOrigin(int x, int y);
    void setZ(int z);
    void show();
    void hide();
    void toggleVisibility();
    void move(int x, int y);
}
