package game.ascii.kjam25;

import actor.ActorConstants;
import actor.ascii.text.MutableTextAsciiActor;
import game.ascii.AbstractAsciiGame;
import ui.mouse.ClickEvent;

import java.awt.Color;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class KJam25Game extends AbstractAsciiGame {

    private ThemMap map;
    private List<ExplosionZone> explosionZones;
    private MutableTextAsciiActor topbar;
    private Sidebar sidebar;
    private MaterialHandler materialHandler;
    private Secrets secrets;
    private Player player;
    private GoalMarker goalMarker;
    private MaterialStringifier materialStringifier;

    private List<Moveable> backgroundThings;
    private List<Interactable> interactables;

    private final double MAX_INTERACT_THRESH = 0.6;
    private final double MIN_INTERACT_THRESH = 0.2;
    private double interactionSpeed;
    private double accInteractionDelay;

    private final double MOVE_THRESH = 0.2;
    private double moveSpeed;
    private double accMoveDelay;

    private double energyDecay;

    private MutableTextAsciiActor timeActor, restartMessageActor, successMessageActor;
    Instant startTime;

    public KJam25Game() {
        super("KJam25", Constants.GAMEPLAY_WIDTH + Constants.SIDEBAR_WIDTH, Constants.GAMEPLAY_HEIGHT + Constants.TOPBAR_HEIGHT,Constants.FRAMERATE);
    }

    @Override
    public void setup() {
        this.setBackgroundColor(new Color(0, 155, 0));
        this.setFontSize(16);
        materialHandler = new MaterialHandler();
        secrets = new Secrets();
        materialStringifier = new MaterialStringifier(secrets);
        explosionZones = new ArrayList<>();
        backgroundThings = new ArrayList<>();
        interactables = new ArrayList<>();
        map = new ThemMap(this);
        sidebar = new Sidebar(this);
        player = new Player(this);
        goalMarker = new GoalMarker(this);
        addAreas();
        addExplosionZones();
        addTopbar();
        addTimer();
        addRestartMessage();

        backgroundThings.add(map);
        backgroundThings.add(goalMarker);
        backgroundThings.addAll(explosionZones);
        interactables.addAll(explosionZones);

        interactionSpeed = 1.0;
        accInteractionDelay = 0.0;
        moveSpeed = 1.0;
        accMoveDelay = 0.0;
        energyDecay = 0.00013;

        startTime = Instant.now();
    }

    private void addRestartMessage() {
        restartMessageActor = createSymbolTextActor(Constants.GAMEPLAY_WIDTH);
        restartMessageActor.setOrigin(0, Constants.GAMEPLAY_HEIGHT + Constants.TOPBAR_HEIGHT - 1);
        restartMessageActor.setZ(ActorConstants.Z_OVERLAY+1);
        restartMessageActor.setColor(Color.WHITE);
        restartMessageActor.setText("GENÅBEN FOR AT PRØVE IGEN");

        successMessageActor = createSymbolTextActor(Constants.GAMEPLAY_WIDTH);
        successMessageActor.setOrigin(0, Constants.GAMEPLAY_HEIGHT + Constants.TOPBAR_HEIGHT - 2);
        successMessageActor.setZ(ActorConstants.Z_OVERLAY+1);
        successMessageActor.setColor(Color.WHITE);
        successMessageActor.setText("DU SPLITTEDE THEM I 2!");
    }

    private void addTimer() {
        timeActor = createSymbolTextActor(Constants.SIDEBAR_WIDTH);
        timeActor.setOrigin(Constants.GAMEPLAY_WIDTH, Constants.GAMEPLAY_HEIGHT + Constants.TOPBAR_HEIGHT - 1);
        timeActor.setZ(ActorConstants.Z_OVERLAY+1);
        timeActor.setColor(Color.WHITE);
        timeActor.setText("0:00:00");
        timeActor.show();
    }

    private void addAreas() {
        StandardArea mollegaarden = new StandardArea(this, 9, 19, 7, 2, Color.LIGHT_GRAY);
        mollegaarden.setRecipe(new Recipe(this, List.of(new MaterialWithCount(Material.KORN, 2)), List.of(new MaterialWithCount(Material.MEL, 1))));
        backgroundThings.add(mollegaarden);
        interactables.add(mollegaarden);

        StandardArea brandeKirke = new StandardArea(this, 23, 16, 4, 2, Color.WHITE);
        backgroundThings.add(brandeKirke);
        interactables.add(brandeKirke);

        StandardArea dynamit = new StandardArea(this, 22, 13, 2, 2, new Color(0, 145, 0));
        dynamit.setRecipe(new Recipe(this, List.of(new MaterialWithCount(Material.SALPETER, 3), new MaterialWithCount(Material.TOEMMER, 1)), List.of(new MaterialWithCount(Material.DYNAMIT, 1))));
//        dynamit.setRecipe(new Recipe(this, List.of(), List.of(new MaterialWithCount(Material.DYNAMIT, 10))));
        dynamit.unlocksDynamite();
        backgroundThings.add(dynamit);
        interactables.add(dynamit);

        BikeArea wintherCykler = new BikeArea(this, 36, 12, 4, 2, Color.GRAY);
        wintherCykler.setRecipe(new Recipe(this, List.of(new MaterialWithCount(Material.METAL, 80), new MaterialWithCount(Material.PLASTIK, 20)), List.of()));
        backgroundThings.add(wintherCykler);
        interactables.add(wintherCykler);

        StandardArea mejeri = new StandardArea(this, 41, 16, 4, 2, Color.LIGHT_GRAY);
        mejeri.setRecipe(new Recipe(this, List.of(), List.of(new MaterialWithCount(Material.MAELK, 1))));
        backgroundThings.add(mejeri);
        interactables.add(mejeri);

        EnergyArea bager = new EnergyArea(this, 46, 22, 3, 2, Color.ORANGE);
        bager.setRecipe(new Recipe(this, List.of(new MaterialWithCount(Material.MEL, 3), new MaterialWithCount(Material.MAELK, 1)), List.of()), 0.1);
        backgroundThings.add(bager);
        interactables.add(bager);

        StandardArea genbrugsplads = new StandardArea(this, 36, 29, 9, 3, new Color(110, 80, 60));
        genbrugsplads.setRecipe(new Recipe(this, List.of(), List.of(new MaterialWithCount(Material.PLASTIK, 1))));
        genbrugsplads.setRareDrop(new Recipe(this, List.of(), List.of(new MaterialWithCount(Material.GULD, 1))));
        backgroundThings.add(genbrugsplads);
        interactables.add(genbrugsplads);

        StandardArea tommerby = new StandardArea(this, 42, 36, 6, 4, new Color(0, 100, 0));
        tommerby.setRecipe(new Recipe(this, List.of(), List.of(new MaterialWithCount(Material.TOEMMER, 1))));
        backgroundThings.add(tommerby);
        interactables.add(tommerby);

        EnergyArea labyrinthia = new EnergyArea(this, 49, 12, 9, 3, Color.GREEN);
        labyrinthia.setRecipe(new Recipe(this, List.of(), List.of()), 0.015);
        backgroundThings.add(labyrinthia);
        interactables.add(labyrinthia);

        StandardArea salpeter = new StandardArea(this, 56, 9, 2, 2, new Color(0, 145, 0));
        salpeter.setRecipe(new Recipe(this, List.of(new MaterialWithCount(Material.GULD, 5)), List.of(new MaterialWithCount(Material.SALPETER, 1))));
        salpeter.unlocksSalpeter();
        backgroundThings.add(salpeter);
        interactables.add(salpeter);

        StandardArea bilgenbrug = new StandardArea(this, 54, 17, 8, 4, Color.GRAY);
        bilgenbrug.setRecipe(new Recipe(this, List.of(), List.of(new MaterialWithCount(Material.METAL, 2))));
        bilgenbrug.setRareDrop(new Recipe(this, List.of(), List.of(new MaterialWithCount(Material.GULD, 1))));
        backgroundThings.add(bilgenbrug);
        interactables.add(bilgenbrug);

        EnergyArea golfbane = new EnergyArea(this, 55, 23, 16, 5, Color.GREEN);
        golfbane.setRecipe(new Recipe(this, List.of(), List.of()), 0.01);
        backgroundThings.add(golfbane);
        interactables.add(golfbane);

        StandardArea marker = new StandardArea(this, 12, 22, 20, 10, Color.ORANGE);
        marker.setRecipe(new Recipe(this, List.of(), List.of(new MaterialWithCount(Material.KORN, 5))));
        backgroundThings.add(marker);
        interactables.add(marker);
    }

    private void addExplosionZones() {
        explosionZones.add(new ExplosionZone(this, 33, 5));
        explosionZones.add(new ExplosionZone(this, 33, 10));
        explosionZones.add(new ExplosionZone(this, 33, 15));
        explosionZones.add(new ExplosionZone(this, 33, 20));
        explosionZones.add(new ExplosionZone(this, 33, 25));
        explosionZones.add(new ExplosionZone(this, 33, 30));
        explosionZones.add(new ExplosionZone(this, 33, 35));
        explosionZones.add(new ExplosionZone(this, 33, 40));
    }

    private void addTopbar() {
        topbar = createSymbolTextActor(Constants.GAMEPLAY_WIDTH + Constants.SIDEBAR_WIDTH);
        topbar.setBackground(Color.BLACK);
        topbar.setColor(Color.WHITE);
        topbar.setZ(ActorConstants.Z_OVERLAY);
        topbar.show();
    }

    private void moveTowards(int x, int y) {
        int xDir = Math.max(-1, Math.min(1, x - player.getX()));
        int yDir = Math.max(-1, Math.min(1, y - player.getY()));
        for (Moveable backgroundThing : backgroundThings) {
            backgroundThing.move(-xDir, -yDir);
        }
        player.move(xDir, yDir);
    }

    public int getPlayerX() {
        return player.getX();
    }
    public int getPlayerY() {
        return player.getY();
    }
    public MaterialHandler getMaterialHandler() {
        return materialHandler;
    }
    public MaterialStringifier getMaterialStringifier() {
        return materialStringifier;
    }
    public Sidebar getSidebar() {
        return sidebar;
    }
    public void unlockBike() {
        secrets.unlockBike();
        moveSpeed = 2.0;
    }

    private void checkInteractions() {
        for (Interactable interactable : interactables) {
            if (interactable.canInteract()) {
                boolean success = interactable.interact();
                if (success) {
                    materialHandler.drainEnergy(0.005);
                    sidebar.updateEnergy();
                }
            }
        }
    }

    @Override
    public void tick(double deltaTime) {

        accInteractionDelay += interactionSpeed * deltaTime / Constants.FRAMERATE;
        double interactThresh = (1 - materialHandler.energy) * (MAX_INTERACT_THRESH - MIN_INTERACT_THRESH) + MIN_INTERACT_THRESH;
        if (accInteractionDelay > interactThresh) {
            setTopBarText("");
            checkInteractions();
            accInteractionDelay -= interactThresh;
        }

        accMoveDelay += moveSpeed * deltaTime / Constants.FRAMERATE;
        if (accMoveDelay > MOVE_THRESH) {
            moveTowards(goalMarker.getX(), goalMarker.getY() - Constants.TOPBAR_HEIGHT);
            accMoveDelay -= MOVE_THRESH;
        }

        materialHandler.drainEnergy(energyDecay * deltaTime);

        if (explosionZones.stream().allMatch(ExplosionZone::isExploded)) {
            gameOver();
        }
    }

    private void handleTimer() {
        Duration elapsed = Duration.between(startTime, Instant.now());
        long hours = elapsed.toHours();
        long minutes = elapsed.toMinutesPart();
        long seconds = elapsed.toSecondsPart();
        long millis = elapsed.toMillisPart();

        String timeStr = String.format("%02d:%02d:%02d.%03d", hours, minutes, seconds, millis);
        timeActor.setText(timeStr);
    }

    @Override
    public void fixedTick() {
        handleTimer();
        sidebar.updateEnergy();
    }

    @Override
    public void onKeyPressed(KeyEvent e) {

    }

    @Override
    public void onKeyReleased(KeyEvent e) {

    }

    @Override
    public void onKeyTyped(KeyEvent e) {

    }

    @Override
    public void onClick(ClickEvent e) {
        int x = e.getX();
        int y = e.getY();
        if (x >= Constants.GAMEPLAY_WIDTH) return;
        if (y < 1) return;
        if (e.getButton() == 1) {
            goalMarker.setNewGoal(e.getX(), e.getY());
        } else if (e.getButton() == 3) {
            tryPlantDynamite(x, y);
        }
    }

    private void tryPlantDynamite(int x, int y) {
        if (x != Constants.X_MID || y != Constants.Y_MID + 1) return;
        for (ExplosionZone expZone : explosionZones) {
            if (expZone.isExploded()) continue;
            if (!expZone.canInteract()) continue;
            if (!materialHandler.hasMaterials(List.of(new MaterialWithCount(Material.DYNAMIT, 1)))) continue;
            materialHandler.removeMaterials(List.of(new MaterialWithCount(Material.DYNAMIT, 1)));
            expZone.explode();
            sidebar.updateTexts();
        }
    }

    public void setTopBarText(String text) {
        topbar.setText(text);
    }

    public Secrets getSecrets() {
        return secrets;
    }

    public void updateSidebarMaterials() {
        sidebar.updateTexts();
    }

    private void gameOver() {
        stopGameLoop();
        restartMessageActor.show();
        successMessageActor.show();
    }

}
