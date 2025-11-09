package game.ascii.kjam25;

public class MaterialWithCount {
    public final Material material;
    public final int count;
    public MaterialWithCount(Material material, int count) {
        this.material = material;
        this.count = count;
    }

    public String stringify(MaterialStringifier stringifier) {
        String materialStr = stringifier.stringify(material);
        return String.format(materialStr + " x%02d", count);
    }
}
