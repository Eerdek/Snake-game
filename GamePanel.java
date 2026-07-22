import javax.swing.*; 
import java.awt.*; // График дүрслэл хийхэд зориулсан сан
import java.awt.event.*; // Товчлуур дарах болон үйлдэл хянахад хэрэгтэй сан
import java.util.ArrayList; 

public class GamePanel extends JPanel implements ActionListener {
    private final int SCREEN_WIDTH = 600; 
    private final int SCREEN_HEIGHT = 600;
    private final int UNIT_SIZE = 25; //могойн биеийн эсийн хэмжээ
    private final int DELAY = 100; // Хөдөлгөөний хурд(миллисекундээр)

    private Snake snake; // Могойг илэрхийлэх объект
    private Food food; // Хоолыг илэрхийлэх объект
    private Timer timer; // Тоглоомын давталтыг удирдах Timer
    private boolean running = false; // Тоглоом ажиллаж байгаа эсэхийг шалгах хувьсагч
    private int score = 0; // Оноо хадгалах хувьсагч

    private JButton restartButton; //restart func
    public GamePanel() {
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        // Товчлуур дарах үйлдлийг хянах адаптер func duudah
        this.addKeyListener(new MyKeyAdapter());

        restartButton = new JButton("Restart"); //товч үүсгэнэ
        restartButton.setFocusable(false); //towch nuuh
        restartButton.addActionListener(e -> restartGame()); //restart game func duudna
        restartButton.setBounds(SCREEN_WIDTH / 2 - 50, SCREEN_HEIGHT / 2 + 50, 100, 40); // Товчны байрлал ба хэмжээ
        restartButton.setVisible(false); //towch nuuh
        this.setLayout(null); //duriin gazar bairluulahiin tuld null bolgoh heregtei
        this.add(restartButton);  //JFrame дээр нэмнэ

        startGame();
    }

    public void startGame() {
        // Могойг тоглоомын төвд байрлуулах
        snake = new Snake(SCREEN_WIDTH / 2, SCREEN_HEIGHT / 2, UNIT_SIZE);
        // Хоолыг үүсгэх
        food = new Food(UNIT_SIZE, SCREEN_WIDTH, SCREEN_HEIGHT);
        // Тоглоомыг эхлүүлсэн төлөвт оруулах
        running = true;
        // Давталтын хугацааг тохируулах
        timer = new Timer(DELAY, this);
        // Таймерийг эхлүүлэх
        timer.start();
    }

    // JPanel-ийн зурах функцийг давхар бичих (override хийх)
    @Override
    protected void paintComponent(Graphics g) {
        // Эхний графикийг дуудаж зурах
        super.paintComponent(g);
        if (running) {
            food.draw(g); // Хоолыг зурах
            snake.draw(g); // Могойг зурах
            drawScore(g); // Оноог харуулах
        } else {
            gameOver(g);
        }
    }

    // Оноог дэлгэц дээр харуулах функц
    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE); 
        g.setFont(new Font("Ink Free", Font.BOLD, 20)); 
        g.drawString("Score: " + score, SCREEN_WIDTH - 120, 30);
    }

    // Могой хоол идэж байгаа эсэхийг шалгах
    public void checkFood() {
        if (snake.getHead().x == food.getX() && snake.getHead().y == food.getY()) {
            snake.grow(); // Могойг томруулах
            food.newLocation(); // Хоолын байршлыг өөрчлөх
            score += 10; // Оноо нэмэх
        }
    }

    // Могой мөргөлдсөн эсэхийг шалгах
    public void checkCollisions() {
        if (snake.checkCollision() || 
            snake.getHead().x < 0 || snake.getHead().x >= SCREEN_WIDTH || 
            snake.getHead().y < 0 || snake.getHead().y >= SCREEN_HEIGHT) {
            running = false; // Тоглоомыг зогсоох
            timer.stop(); // Таймерийг зогсоох
            restartButton.setVisible(true); // Дахин эхлүүлэх товчийг гаргах
        }
    }

    // Тоглоом дуусах үед харуулах функц
    public void gameOver(Graphics g) {
        g.setColor(Color.RED); // Улаан өнгөөр бичих
        g.setFont(new Font("Ink Free", Font.BOLD, 50)); 
        FontMetrics metrics = getFontMetrics(g.getFont()); // Текстийн хэмжээг авах
        g.drawString("Game Over", (SCREEN_WIDTH - metrics.stringWidth("Game Over")) / 2, SCREEN_HEIGHT / 2); // "Game Over" бичих
        g.setColor(Color.RED);
        g.setFont(new Font("Ink Free", Font.BOLD, 20));
        g.drawString("Score: " + score, SCREEN_WIDTH - 120, 30); // Оноог харуулах
    }

    private void restartGame() {
        score = 0; // Оноог тэглэх
        startGame(); // Тоглоомыг шинээр эхлүүлэх
        restartButton.setVisible(false); // Товчийг нуух
        repaint(); // Дэлгэц reset
    }

    // Таймерийн үйлдэл бүрт дуудагдах функц
    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            snake.move(); // Могойг хөдөлгөх
            checkFood(); // Хоол идсэн эсэхийг шалгах
            checkCollisions(); // Мөргөлдсөн эсэхийг шалгах
        }
        repaint(); // Дэлгэц reset
    }

    // Товчлуур дарах үйлдлийг хянах дотоод класс
    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_A -> {
                    if (snake.getDirection() != 'R') snake.setDirection('L'); // 'A' for Left
                }
                case KeyEvent.VK_D -> {
                    if (snake.getDirection() != 'L') snake.setDirection('R'); // 'D' for Right
                }
                case KeyEvent.VK_W -> {
                    if (snake.getDirection() != 'D') snake.setDirection('U'); // 'W' for Up
                }
                case KeyEvent.VK_S -> {
                    if (snake.getDirection() != 'U') snake.setDirection('D'); // 'S' for Down
                }
                case KeyEvent.VK_LEFT -> {
                    if (snake.getDirection() != 'R') snake.setDirection('L');
                }
                case KeyEvent.VK_RIGHT -> {
                    if (snake.getDirection() != 'L') snake.setDirection('R');
                }
                case KeyEvent.VK_UP -> {
                    if (snake.getDirection() != 'D') snake.setDirection('U');
                }
                case KeyEvent.VK_DOWN -> {
                    if (snake.getDirection() != 'U') snake.setDirection('D');
                }
            }
        }
    }
}
