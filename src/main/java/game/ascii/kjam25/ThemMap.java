package game.ascii.kjam25;

import actor.ActorConstants;
import actor.ascii.composite.*;
import game.ascii.AbstractAsciiGame;

import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class ThemMap implements Moveable {
    MutableCompositeAsciiActor actor;
    public ThemMap(AbstractAsciiGame game) {
        actor = game.createSymbolCompositeActor(Constants.MAP_WIDTH, Constants.MAP_HEIGHT);
        actor.setZ(ActorConstants.Z_BACKGROUND);
        actor.setOrigin(0, Constants.TOPBAR_HEIGHT);
        loadMapSymbols();
        loadMapColors();
        loadMapBackgrounds();
        actor.show();
    }



    private void loadMapSymbols() {
        String fileName = "kjam25/mapSymbols.txt";

        // Load the file as a stream using the class loader
        InputStream inputStream = ThemMap.class.getClassLoader().getResourceAsStream(fileName);

        if (inputStream == null) {
            System.out.println("File not found in resources!");
            return;
        }

        char[][] mapSymbols = new char[Constants.MAP_WIDTH][Constants.MAP_HEIGHT];
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            int y = 0;
            while ((line = reader.readLine()) != null) {
                for (int x = 0; x < line.length(); x++) {
                    mapSymbols[x][y] = line.charAt(x);
                }
                y++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        actor.setSymbols(mapSymbols);
    }
    private void loadMapColors() {
        String fileName = "kjam25/mapColors.txt";

        // Load the file as a stream using the class loader
        InputStream inputStream = ThemMap.class.getClassLoader().getResourceAsStream(fileName);

        if (inputStream == null) {
            System.out.println("File not found in resources!");
            return;
        }

        char[][] mapColors = new char[Constants.MAP_WIDTH][Constants.MAP_HEIGHT];
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            int y = 0;
            while ((line = reader.readLine()) != null) {
                for (int x = 0; x < line.length(); x++) {
                    mapColors[x][y] = line.charAt(x);
                }
                y++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        actor.setColors(mapColors, getSymbolColorMap());
    }
    private void loadMapBackgrounds() {
        String fileName = "kjam25/mapBackgrounds.txt";

        // Load the file as a stream using the class loader
        InputStream inputStream = ThemMap.class.getClassLoader().getResourceAsStream(fileName);

        if (inputStream == null) {
            System.out.println("File not found in resources!");
            return;
        }

        char[][] mapBackgrounds = new char[Constants.MAP_WIDTH][Constants.MAP_HEIGHT];
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            int y = 0;
            while ((line = reader.readLine()) != null) {
                for (int x = 0; x < line.length(); x++) {
                    mapBackgrounds[x][y] = line.charAt(x);
                }
                y++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        actor.setBackgrounds(mapBackgrounds, getBackgroundColorMap());
    }
    private ColorMap getSymbolColorMap() {
        MutableColorMap colorMap = new EmptyColorMap();
        colorMap.addMapping('Y', Color.YELLOW);
        colorMap.addMapping('W', Color.WHITE);
        return colorMap;
    }
    private ColorMap getBackgroundColorMap() {
        MutableColorMap colorMap = new EmptyColorMap();
        colorMap.addMapping('U', Color.BLUE);
        return colorMap;
    }

    @Override
    public void move(int dx, int dy) {
        actor.move(dx, dy);
    }
}
