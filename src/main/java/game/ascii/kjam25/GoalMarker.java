package game.ascii.kjam25;

import actor.ActorConstants;
import actor.ascii.MutableAsciiActor;

import java.awt.*;

public class GoalMarker implements Moveable {
    private KJam25Game game;
    private MutableAsciiActor actor;
    private int x, y;
    public GoalMarker(KJam25Game game) {
        this.game = game;
        actor = game.createSymbolActor();
        actor.setSymbol('□');
        actor.setColor(Color.RED);
        actor.setZ(ActorConstants.Z_FOREGROUND-1);
        x = Constants.X_MID;
        y = Constants.Y_MID + Constants.TOPBAR_HEIGHT;
    }

    public void setNewGoal(int x, int y) {
        this.x = x + game.getPlayerX() - Constants.X_MID;
        this.y = y + game.getPlayerY() - Constants.Y_MID;
        actor.moveTo(x, y);
        actor.show();
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }

    @Override
    public void move(int dx, int dy) {
        actor.move(dx, dy);
    }
}
