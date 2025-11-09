package game.ascii.kjam25;

import actor.ascii.rectangle.MutableRectangleAsciiActor;

import java.awt.Color;
import java.util.Random;

public class StandardArea implements Moveable, Interactable {
    private int w, h;
    private int xOrigin, yOrigin;
    private MutableRectangleAsciiActor actor;
    private Recipe recipe, rareRecipe;
    private KJam25Game game;
    private boolean unlocksSalpeter, unlocksDynamite;
    public StandardArea(KJam25Game game, int x, int y, int width, int height, Color col) {
        this.game = game;
        xOrigin = x;
        yOrigin = y;
        w = width;
        h = height;
        unlocksSalpeter = unlocksDynamite = false;
        actor = game.createBackgroundRectangleActor(w, h);
        actor.setOrigin(x, y + Constants.TOPBAR_HEIGHT);
        actor.setBackground(col);
        actor.show();
    }

    public void setRecipe(Recipe recipe) {
        this.recipe = recipe;
    }

    public void setRareDrop(Recipe recipe) {
        this.rareRecipe = recipe;
    }

    public void unlocksSalpeter() {
        unlocksSalpeter = true;
    }
    public void unlocksDynamite() {
        unlocksDynamite = true;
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
            game.setTopBarText("Her sker der ikke noget...");
            return false;
        }
        game.setTopBarText(recipe.toString());
        boolean success = recipe.tryBuy();
        if (unlocksSalpeter && success) {
            game.getSecrets().unlockSalpeter();
            game.getSidebar().showUnlockedMaterials();
        }
        if (unlocksDynamite && success) {
            game.getSecrets().unlockDynamite();
            game.getSidebar().showUnlockedMaterials();
        }
        if (rareRecipe != null && (new Random().nextInt(10) < 4)) {
            rareRecipe.tryBuy();
        }
        return success;
    }
}
