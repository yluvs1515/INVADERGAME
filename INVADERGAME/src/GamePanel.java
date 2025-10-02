import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

import javax.swing.JPanel;

public class GamePanel extends JPanel implements KeyListener, Runnable {
    private int panelWidth = 400, panelHeight = 600;
    private Player player;
    private ArrayList<Bullet> bullets;
    private ArrayList<Invader> invaders;
    private Thread gameThread;
    private boolean running = false;

    private int invaderDirection = 1; // 1:右, -1:左
    private int invaderSpeed = 2;

    public GamePanel() {
        setPreferredSize(new Dimension(panelWidth, panelHeight));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        player = new Player(panelWidth/2 - 20, panelHeight - 60);
        bullets = new ArrayList<>();
        invaders = new ArrayList<>();
        
        for(int row=0; row<3; row++) {
            for(int col=0; col<5; col++) {
                invaders.add(new Invader(50 + col*60, 50 + row*40));
            }
        }
    }

    public void startGame() {
        running = true;
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        while(running) {
            updateGame();
            repaint();
            try { Thread.sleep(16); } catch (InterruptedException e) { e.printStackTrace(); }
        }
    }

    private void updateGame() {
        // 弾の移動
        for(int i=0; i<bullets.size(); i++) {
            Bullet b = bullets.get(i);
            b.move();
            if(b.getY() < 0) bullets.remove(i--);
        }

        // 弾と敵の衝突
        for(int i=0; i<bullets.size(); i++) {
            Bullet b = bullets.get(i);
            for(int j=0; j<invaders.size(); j++) {
                Invader inv = invaders.get(j);
                if(inv.isAlive() && b.getBounds().intersects(inv.getBounds())) {
                    inv.setAlive(false);
                    bullets.remove(i--);
                    break;
                }
            }
        }

        // 敵の移動
        boolean changeDirection = false;
        for(Invader inv : invaders) {
            if(!inv.isAlive()) continue;
            inv.move(invaderDirection * invaderSpeed, 0);
            if(inv.getX() <= 0 || inv.getX() >= panelWidth - inv.getWidth()) {
                changeDirection = true;
            }
        }
        if(changeDirection) {
            invaderDirection *= -1;
            for(Invader inv : invaders) {
                if(inv.isAlive()) inv.move(0, 20); // 下に移動
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        player.draw(g);

        g.setColor(Color.YELLOW);
        for(Bullet b : bullets) b.draw(g);

        g.setColor(Color.RED);
        for(Invader inv : invaders) if(inv.isAlive()) inv.draw(g);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_LEFT) player.move(-10, 0);
        if(e.getKeyCode() == KeyEvent.VK_RIGHT) player.move(10, 0);
        if(e.getKeyCode() == KeyEvent.VK_SPACE) bullets.add(new Bullet(player.getX() + 15, player.getY()));
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}