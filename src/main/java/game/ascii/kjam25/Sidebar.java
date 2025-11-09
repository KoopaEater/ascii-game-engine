package game.ascii.kjam25;

import actor.ActorConstants;
import actor.ascii.rectangle.MutableRectangleAsciiActor;
import actor.ascii.text.MutableTextAsciiActor;

import java.awt.*;

public class Sidebar {
    private KJam25Game game;
    private Secrets secrets;
    private MaterialHandler materialHandler;
    private MutableTextAsciiActor kornText, toemmerText, metalText, guldText, plastikText, maelkText, melText, salpeterText, dynamitText;
    private MutableTextAsciiActor energyBar;
    public Sidebar(KJam25Game game) {
        this.game = game;
        secrets = game.getSecrets();
        materialHandler = game.getMaterialHandler();
        createBackground();
        createText();
        updateTexts();
        showUnlockedMaterials();
        createEnergyBar();
        updateEnergy();
    }

    private void createBackground() {
        MutableRectangleAsciiActor background = game.createBackgroundRectangleActor(Constants.SIDEBAR_WIDTH, Constants.GAMEPLAY_HEIGHT);
        background.setBackground(Color.BLACK);
        background.setZ(ActorConstants.Z_OVERLAY);
        background.setOrigin(Constants.GAMEPLAY_WIDTH, Constants.TOPBAR_HEIGHT);
        background.show();
    }

    private void createText() {
        kornText = game.createSymbolTextActor(Constants.SIDEBAR_WIDTH);
        initText(kornText, 0);
        toemmerText = game.createSymbolTextActor(Constants.SIDEBAR_WIDTH);
        initText(toemmerText, 1);
        metalText = game.createSymbolTextActor(Constants.SIDEBAR_WIDTH);
        initText(metalText, 2);
        guldText = game.createSymbolTextActor(Constants.SIDEBAR_WIDTH);
        initText(guldText, 3);
        plastikText = game.createSymbolTextActor(Constants.SIDEBAR_WIDTH);
        initText(plastikText, 4);
        maelkText = game.createSymbolTextActor(Constants.SIDEBAR_WIDTH);
        initText(maelkText, 5);
        melText = game.createSymbolTextActor(Constants.SIDEBAR_WIDTH);
        initText(melText, 6);
        salpeterText = game.createSymbolTextActor(Constants.SIDEBAR_WIDTH);
        initText(salpeterText, 7);
        dynamitText = game.createSymbolTextActor(Constants.SIDEBAR_WIDTH);
        initText(dynamitText, 8);
    }

    private void initText(MutableTextAsciiActor actor, int i) {
        actor.setColor(Color.WHITE);
        actor.setZ(ActorConstants.Z_OVERLAY+1);
        actor.setOrigin(Constants.GAMEPLAY_WIDTH, 3+i);
    }

    public void updateTexts() {
        kornText.setText("KORN     x" + paddedNum(materialHandler.getCount(Material.KORN)));
        toemmerText.setText("TØMMER   x" + paddedNum(materialHandler.getCount(Material.TOEMMER)));
        metalText.setText("METAL    x" + paddedNum(materialHandler.getCount(Material.METAL)));
        guldText.setText("GULD     x" + paddedNum(materialHandler.getCount(Material.GULD)));
        plastikText.setText("PLASTIK  x" + paddedNum(materialHandler.getCount(Material.PLASTIK)));
        maelkText.setText("MÆLK     x" + paddedNum(materialHandler.getCount(Material.MAELK)));
        melText.setText("MEL      x" + paddedNum(materialHandler.getCount(Material.MEL)));
        salpeterText.setText("SALPETER x" + paddedNum(materialHandler.getCount(Material.SALPETER)));
        dynamitText.setText("DYNAMIT  x" + paddedNum(materialHandler.getCount(Material.DYNAMIT)));
    }

    public void showUnlockedMaterials() {
        kornText.show();
        toemmerText.show();
        metalText.show();
        guldText.show();
        plastikText.show();
        maelkText.show();
        melText.show();
        if (secrets.isSalpeterUnlocked()) salpeterText.show();
        if (secrets.isDynamiteUnlocked()) dynamitText.show();
    }

    private String paddedNum(int num) {
        return String.format("%02d", num);
    }

    private void createEnergyBar() {
        energyBar = game.createSymbolTextActor(Constants.SIDEBAR_WIDTH);
        energyBar.setZ(ActorConstants.Z_OVERLAY + 1);
        energyBar.setOrigin(Constants.GAMEPLAY_WIDTH, 1);
        energyBar.setColor(Color.GREEN);
        energyBar.show();
    }

    public void updateEnergy() {
        int energy = materialHandler.getEnergyLevel();
        char[] chars = new char[Constants.SIDEBAR_WIDTH];
        for (int i = 0; i < energy; i++) {
            chars[i] = '■';
        }
        for (int i = energy; i < Constants.SIDEBAR_WIDTH; i++) {
            chars[i] = '□';
        }
        energyBar.setText(String.valueOf(chars));
    }
}
