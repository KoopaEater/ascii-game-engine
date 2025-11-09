package game.ascii.kjam25;

import actor.ascii.rectangle.MutableRectangleAsciiActor;

import java.awt.*;

public class EnergyArea implements Interactable, Moveable{
    private int w, h;
    private int xOrigin, yOrigin;
    private MutableRectangleAsciiActor actor;
    private Recipe recipe;
    private double energyAmount;
    private KJam25Game game;
    public EnergyArea(KJam25Game game, int x, int y, int width, int height, Color col) {
        this.game = game;
        xOrigin = x;
        yOrigin = y;
        w = width;
        h = height;
        energyAmount = 0;
        actor = game.createBackgroundRectangleActor(w, h);
        actor.setOrigin(x, y + Constants.TOPBAR_HEIGHT);
        actor.setBackground(col);
        actor.show();
    }

    public void setRecipe(Recipe recipe, double energyAmount) {
        this.recipe = recipe;
        this.energyAmount = energyAmount;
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
        game.setTopBarText(recipe.toString() + "ENERGI");
        if (game.getMaterialHandler().getEnergyLevel() >= Constants.SIDEBAR_WIDTH) return false;
        boolean success = recipe.tryBuy();
        if (success) {
            game.getMaterialHandler().addEnergy(energyAmount);
            game.getSidebar().updateEnergy();
        }
        return success;
    }
}
