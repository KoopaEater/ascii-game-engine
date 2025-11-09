package actor.ascii.composite;

import actor.ascii.AsciiActor;
import actor.ascii.Collider;
import actor.ascii.SymbolAsciiActor;
import actor.ascii.observer.AsciiActorObservable;
import actor.ascii.observer.AsciiActorObserver;

import java.awt.*;

public class SymbolCompositeAsciiActor implements MutableCompositeAsciiActor, AsciiActorObservable, Collider {
    private int w, h;
    private int xOrigin, yOrigin;
    private boolean visible;
    private SymbolAsciiActor[][] actors;
    public SymbolCompositeAsciiActor(int xSymbols, int ySymbols) {
        w = xSymbols;
        h = ySymbols;
        xOrigin = yOrigin = 0;
        visible = false;
        actors = new SymbolAsciiActor[w][h];
        fillActors();
    }
    private void fillActors() {
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                actors[x][y] = new SymbolAsciiActor();
            }
        }
        moveActorsToCorrectLocation();
    }
    private void moveActorsToCorrectLocation() {
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                actors[x][y].moveTo(xOrigin + x, yOrigin + y);
            }
        }
    }
    @Override
    public void setSymbols(char[][] symbols) {
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                char symbol = symbols[x][y];
                actors[x][y].setSymbol(symbol);
            }
        }
    }

    @Override
    public void setColors(char[][] colors, ColorMap colorMap) {
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                char colorChar = colors[x][y];
                Color color = colorMap.getColor(colorChar);
                if (color == null) {
                    continue;
                }
                actors[x][y].setColor(color);
            }
        }
    }

    @Override
    public void setBackgrounds(char[][] colors, ColorMap colorMap) {
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                char colorChar = colors[x][y];
                Color color = colorMap.getColor(colorChar);
                if (color == null) {
                    actors[x][y].removeBackground();
                    continue;
                }
                actors[x][y].setBackground(color);
            }
        }
    }

    @Override
    public void setOrigin(int x, int y) {
        xOrigin = x;
        yOrigin = y;
        moveActorsToCorrectLocation();
    }

    @Override
    public void setZ(int z) {
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                actors[x][y].setZ(z);
            }
        }
    }

    private void updateVisibility() {
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                if (visible) {
                    actors[x][y].show();
                } else {
                    actors[x][y].hide();
                }
            }
        }
    }

    @Override
    public void show() {
        visible = true;
        updateVisibility();
    }

    @Override
    public void hide() {
        visible = false;
        updateVisibility();
    }

    @Override
    public void toggleVisibility() {
        visible = !visible;
        updateVisibility();
    }

    @Override
    public void move(int dx, int dy) {
        xOrigin += dx;
        yOrigin += dy;
        moveActorsToCorrectLocation();
    }

    @Override
    public AsciiActor[][] getActors() {
        return actors;
    }

    @Override
    public void addObserver(AsciiActorObserver observer) {
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                actors[x][y].addObserver(observer);
            }
        }
    }

    @Override
    public void removeObserver(AsciiActorObserver observer) {
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                SymbolAsciiActor actor = actors[x][y];
                actor.removeObserver(observer);
            }
        }
    }

    @Override
    public int getX() {
        return xOrigin;
    }

    @Override
    public int getY() {
        return yOrigin;
    }

    @Override
    public int getWidth() {
        return w;
    }

    @Override
    public int getHeight() {
        return h;
    }
}
