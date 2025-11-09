package game.ascii.kjam25;

public class MaterialStringifier {
    private Secrets secrets;
    public MaterialStringifier(Secrets secrets) {
        this.secrets = secrets;
    }
    public String stringify(Material material) {
        return switch (material) {
            case SALPETER -> secrets.isSalpeterUnlocked() ? material.toString() : "???";
            case DYNAMIT -> secrets.isDynamiteUnlocked() ? material.toString() : "???";
            default -> material.toString();
        };
    }
}
