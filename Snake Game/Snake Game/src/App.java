import javax.swing.*;

public class App {
    public static void main(String[] args) throws Exception {
        int boardHeight = 600;
        int boardWidth = boardHeight;


        JFrame frame = new JFrame("Snake Game");
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null); // opens window at center of screen
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // exits when u click X in top right

        SnakeGame snake = new SnakeGame(boardHeight, boardWidth);
        frame.add(snake);
        frame.pack();
        snake.requestFocus(); //  make snake game listen to key listener

    }
}
