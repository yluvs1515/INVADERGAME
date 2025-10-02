import java.awt.Graphics;
import java.awt.Rectangle;

public class Bullet {
    private int x, y, width=5, height=10;
    private int speed = 10;

    public Bullet(int x, int y) { this.x = x; this.y = y; }

    public void move() { y -= speed; }

    public void draw(Graphics g) { g.fillRect(x, y, width, height); }

    public int getY() { return y; }
    public Rectangle getBounds() { return new Rectangle(x, y, width, height); }
}