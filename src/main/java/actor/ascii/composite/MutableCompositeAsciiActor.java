package actor.ascii.composite;

public interface MutableCompositeAsciiActor extends CompositeAsciiActor {
    void setSymbols(char[][] symbols);
    void setColors(char[][] colors, ColorMap colorMap);
    void setBackgrounds(char[][] colors, ColorMap colorMap);
    void setOrigin(int x, int y);
    void setZ(int z);
    void show();
    void hide();
    void toggleVisibility();
    void move(int dx, int dy);
}
