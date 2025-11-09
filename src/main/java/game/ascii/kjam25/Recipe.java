package game.ascii.kjam25;

import java.util.List;
import java.util.stream.Collectors;

public class Recipe {
    private List<MaterialWithCount> buys, sells;
    private KJam25Game game;
    public Recipe(KJam25Game game, List<MaterialWithCount> buys, List<MaterialWithCount> sells) {
        this.buys = buys;
        this.sells = sells;
        this.game = game;
    }
    public boolean tryBuy() {
        MaterialHandler materialHandler = game.getMaterialHandler();
        if (!materialHandler.hasMaterials(buys)) return false;
        if (materialHandler.addingWouldOverflow(sells)) return false;
        materialHandler.removeMaterials(buys);
        materialHandler.addMaterials(sells);
        game.updateSidebarMaterials();
        return true;
    }

    @Override
    public String toString() {
        String buysStr = buys.stream().map(matCount -> matCount.stringify(game.getMaterialStringifier())).collect(Collectors.joining(" + "));
        String sellsStr = sells.stream().map(matCount -> matCount.stringify(game.getMaterialStringifier())).collect(Collectors.joining(" + "));
        return buysStr + " → " + sellsStr;
    }
}
