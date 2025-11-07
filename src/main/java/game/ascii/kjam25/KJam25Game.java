package game.ascii.kjam25;

import actor.ascii.MutableAsciiActor;
import game.ascii.AbstractAsciiGame;
import ui.mouse.ClickEvent;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class KJam25Game extends AbstractAsciiGame {

    private MutableAsciiActor actor, otherActor;
    private double xval = 1;
    private char[][] mapSymbols;
    private MutableAsciiActor[][] mapActors;

    public KJam25Game() {
        super("KJam25", Constants.MAP_WIDTH, Constants.MAP_HEIGHT,2);
    }

    @Override
    public void setup() {
        mapSymbols = new char[Constants.MAP_WIDTH][Constants.MAP_HEIGHT];
        mapActors = new MutableAsciiActor[Constants.MAP_WIDTH][Constants.MAP_HEIGHT];
        loadMap();
        createMapActors();
        this.setBackgroundColor(Color.BLACK);
        this.setFontSize(16);

    }

    @Override
    public void tick(double deltaTime) {

    }

    @Override
    public void fixedTick() {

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

    }

    private void loadMap() {
        String fileName = "kjam25/map.txt";

        // Load the file as a stream using the class loader
        InputStream inputStream = KJam25Game.class.getClassLoader().getResourceAsStream(fileName);

        if (inputStream == null) {
            System.out.println("File not found in resources!");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            int y = 0;
            while ((line = reader.readLine()) != null) {
                for (int x = 0; x < line.length(); x++) {
                    mapSymbols[x][y] = line.charAt(x);
                }
                y++;
                System.out.println(line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void createMapActors() {
        for (int y = 0; y < Constants.MAP_HEIGHT; y++) {
            for (int x = 0; x < Constants.MAP_WIDTH; x++) {
                char symbol = mapSymbols[x][y];
                MutableAsciiActor actor = this.createSymbolActor();
                actor.setSymbol(symbol);
                actor.moveTo(x, y);
                actor.setColor(Color.YELLOW);
                actor.show();
            }
        }
    }
}
