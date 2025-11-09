package game.ascii.kjam25;

import actor.ascii.rectangle.MutableRectangleAsciiActor;

import java.awt.*;

public class BikeArea implements Interactable, Moveable{
    private int w, h;
    private int xOrigin, yOrigin;
    private MutableRectangleAsciiActor actor;
    private Recipe recipe;
    private KJam25Game game;
    public BikeArea(KJam25Game game, int x, int y, int width, int height, Color col) {
        this.game = game;
        xOrigin = x;
        yOrigin = y;
        w = width;
        h = height;
        actor = game.createBackgroundRectangleActor(w, h);
        actor.setOrigin(x, y + Constants.TOPBAR_HEIGHT);
        actor.setBackground(col);
        actor.show();
    }

    public void setRecipe(Recipe recipe) {
        this.recipe = recipe;
    }

    @Override
    public void move(int dx, int dy) {
        actor.move(dx, dy);
    }

    @Override
    public boolean canInteract() {
        if (game.getPlayerX() < xOrigin || game.getPlayerX() >= xOrigin + w) return false;
        if (game.getPlayerY() < yOrigin || game.getPlayerY() >= yOrigin + h) return false;
        return true;
    }

    @Override
    public boolean interact() {
        if (recipe == null) {
            game.setTopBarText("This is no longer interactable");
            return false;
        }
        if (game.getSecrets().isBikeUnlocked()) {
            game.setTopBarText("Du har allerede en cykel");
            return false;
        }
        game.setTopBarText(recipe.toString() + " EN CYKEL");
        boolean success = recipe.tryBuy();
        if (success) {
            game.unlockBike();
        }
        return success;
    }
}
