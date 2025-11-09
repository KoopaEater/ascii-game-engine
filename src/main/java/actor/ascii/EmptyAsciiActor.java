package actor.ascii;

import java.awt.*;

public class EmptyAsciiActor implements AsciiActor, Collider {
    private int x, y;
    public EmptyAsciiActor(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public int getZ() {
        return Integer.MIN_VALUE;
    }

    @Override
    public int getWidth() {
        return 1;
    }

    @Override
    public int getHeight() {
        return 1;
    }

    @Override
    public char getSymbol() {
        return ' ';
    }

    @Override
    public Color getColor() {
        return Color.BLACK;
    }

    @Override
    public Color getBackground() {
        return Color.WHITE;
    }

    @Override
    public boolean hasBackground() {
        return false;
    }

    @Override
    public boolean isVisible() {
        return true;
    }
}
