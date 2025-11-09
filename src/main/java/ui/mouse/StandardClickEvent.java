package ui.mouse;

public class StandardClickEvent implements ClickEvent {
    private int x, y;
    private int button;
    public StandardClickEvent(int x, int y, int button) {
        this.x = x;
        this.y = y;
        this.button = button;
    }
    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public int getButton() {
        return button;
    }
}
