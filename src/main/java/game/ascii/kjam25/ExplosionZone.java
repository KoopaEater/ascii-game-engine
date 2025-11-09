package game.ascii.kjam25;

import actor.ascii.MutableAsciiActor;

import java.awt.Color;
import java.util.List;

public class ExplosionZone implements Moveable, Interactable {
    private int x, y;
    private MutableAsciiActor actor;
    private boolean exploded;
    private KJam25Game game;
    public ExplosionZone(KJam25Game game, int x, int y) {
        this.game = game;
        this.x = x;
        this.y = y;
        exploded = false;
        actor = game.createSymbolActor();
        actor.moveTo(x, y + Constants.TOPBAR_HEIGHT);
        actor.setBackground(new Color(0, 145, 0));
        actor.show();
    }
    public void explode() {
        exploded = true;
        actor.setBackground(Color.DARK_GRAY);
    }

    @Override
    public void move(int dx, int dy) {
        actor.move(dx, dy);
    }

    @Override
    public boolean canInteract() {
        return game.getPlayerX() == x && game.getPlayerY() == y;
    }

    @Override
    public boolean interact() {
        if (!game.getMaterialHandler().hasMaterials(List.of(new MaterialWithCount(Material.DYNAMIT, 1)))) {
            game.setTopBarText("Hmm, det her er et godt sted...");
            return false;
        }
        if (!exploded) {
            game.setTopBarText("Hmm, godt sted... (venstre klik)");
            return false;
        }
        game.setTopBarText("*Ondt grin*");
        return false;
    }

    public boolean isExploded() {
        return exploded;
    }
}
