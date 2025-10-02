import javax.swing.JFrame;

public class InvaderGame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple Invader Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        
        GamePanel panel = new GamePanel();
        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        
        panel.startGame();
    }
}