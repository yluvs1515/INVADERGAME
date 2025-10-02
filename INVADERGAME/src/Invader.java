import java.awt.Graphics;
import java.awt.Rectangle;

public class Invader {
    private int x, y, width=30, height=20;
    private boolean alive = true;

    public Invader(int x, int y) { this.x = x; this.y = y; }

    public void draw(Graphics g) { g.fillRect(x, y, width, height); }

    public void move(int dx, int dy) { x += dx; y += dy; }

    public Rectangle getBounds() { return new Rectangle(x, y, width, height); }
    public boolean isAlive() { return alive; }
    public void setAlive(boolean alive) { this.alive = alive; }

    public int getX() { return x; }
    public int getWidth() { return width; }
}