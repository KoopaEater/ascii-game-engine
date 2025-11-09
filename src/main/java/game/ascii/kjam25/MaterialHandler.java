package game.ascii.kjam25;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MaterialHandler {
    private Map<Material, Integer> materials;
    public double energy;
    public MaterialHandler() {
        materials = new HashMap<>();
        materials.put(Material.KORN, 0);
        materials.put(Material.TOEMMER, 0);
        materials.put(Material.METAL, 0);
        materials.put(Material.GULD, 0);
        materials.put(Material.PLASTIK, 0);
        materials.put(Material.MAELK, 0);
        materials.put(Material.MEL, 0);
        materials.put(Material.SALPETER, 0);
        materials.put(Material.DYNAMIT, 0);

        energy = 0.8;
    }
    public int getEnergyLevel() {
        return (int) Math.ceil(energy * Constants.SIDEBAR_WIDTH);
    }

    public int getCount(Material material) {
        return materials.get(material);
    }

    public boolean hasMaterials(List<MaterialWithCount> matCounts) {
        for (MaterialWithCount matCount : matCounts) {
            if (materials.get(matCount.material) < matCount.count) return false;
        }
        return true;
    }

    public void addMaterials(List<MaterialWithCount> matCounts) {
        for (MaterialWithCount matCount : matCounts) {
            materials.compute(matCount.material, (_, curr) -> curr + matCount.count);
        }
    }

    public void removeMaterials(List<MaterialWithCount> matCounts) {
        for (MaterialWithCount matCount : matCounts) {
            materials.compute(matCount.material, (_, curr) -> curr - matCount.count);
        }
    }

    public boolean addingWouldOverflow(List<MaterialWithCount> matCounts) {
        for (MaterialWithCount matCount : matCounts) {
            if (materials.get(matCount.material) + matCount.count > 99) return true;
        }
        return false;
    }

    public void addEnergy(double energyAmount) {
        energy = Math.min(1, energy + energyAmount);
    }

    public void drainEnergy(double energyAmount) {
        energy = Math.max(0, energy - energyAmount);
    }
}
