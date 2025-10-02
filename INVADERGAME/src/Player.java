import java.awt.Graphics;
import java.awt.Rectangle;

public class Player {
    private int x, y, width=30, height=20;

    public Player(int x, int y) { this.x = x; this.y = y; }

    public void move(int dx, int dy) {
        x += dx;
        y += dy;
        if(x < 0) x = 0;
        if(x > 370) x = 370; // パネル幅 - プレイヤー幅
    }

    public void draw(Graphics g) { g.fillRect(x, y, width, height); }

    public int getX() { return x; }
    public int getY() { return y; }
    public Rectangle getBounds() { return new Rectangle(x, y, width, height); }
}