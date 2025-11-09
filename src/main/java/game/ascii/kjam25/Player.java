package game.ascii.kjam25;

import actor.ActorConstants;
import actor.ascii.MutableAsciiActor;

import java.awt.*;

public class Player {
    private KJam25Game game;
    private MutableAsciiActor actor;
    private int x, y;
    public Player(KJam25Game game) {
        x = Constants.X_MID;
        y = Constants.Y_MID;
        actor = game.createSymbolActor();
        actor.moveTo(Constants.X_MID, Constants.Y_MID + Constants.TOPBAR_HEIGHT);
        actor.setSymbol('☻');
        actor.setColor(new Color(240, 220, 180));
        actor.setZ(ActorConstants.Z_FOREGROUND);
        actor.show();
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public void move(int dx, int dy) {
        x += dx;
        y += dy;
    }
}
