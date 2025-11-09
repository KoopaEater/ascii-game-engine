package actor.ascii;

public class CollisionChecker {
    public static boolean checkCollision(Collider collider1, Collider collider2) {
        if (collider1.getX() + collider1.getWidth() - 1 < collider2.getX()) return false;
        if (collider1.getX() > collider2.getX() + collider2.getWidth() - 1) return false;
        if (collider1.getY() + collider1.getHeight() - 1 < collider2.getY()) return false;
        if (collider1.getY() > collider2.getY() + collider2.getHeight() - 1) return false;
        return true;
    }
}
