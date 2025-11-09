package actor.ascii.rectangle;

import actor.ascii.AsciiActor;
import actor.ascii.Collider;
import actor.ascii.SymbolAsciiActor;
import actor.ascii.observer.AsciiActorObservable;
import actor.ascii.observer.AsciiActorObserver;

import java.awt.*;

public class BackgroundRectangleAsciiActor implements MutableRectangleAsciiActor, AsciiActorObservable, Collider {
    private int w, h;
    private int xOrigin, yOrigin;
    private boolean visible;
    private SymbolAsciiActor[][] actors;
    public BackgroundRectangleAsciiActor(int width, int height) {
        w = width;
        h = height;
        xOrigin = yOrigin = 0;
        fillActors();
        moveActorsToCorrectLocation();
    }
    private void fillActors() {
        actors = new SymbolAsciiActor[w][h];
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                actors[x][y] = new SymbolAsciiActor();
            }
        }
    }
    @Override
    public void setBackground(Color color) {
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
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
    public void move(int x, int y) {
        xOrigin += x;
        yOrigin += y;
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
                actors[x][y].removeObserver(observer);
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
