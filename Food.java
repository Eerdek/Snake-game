import java.awt.*; // График дүрслэлийн санг импортлох
import java.util.Random; 
public class Food { 
    private int x; // Хоолны X байрлал
    private int y; // Хоолны Y байрлал
    private final int UNIT_SIZE; // Хоолны хэмжээ
    private final int SCREEN_WIDTH; // Дэлгэцийн өргөн
    private final int SCREEN_HEIGHT; // Дэлгэцийн өндөр

    public Food(int unitSize, int screenWidth, int screenHeight) {
        this.UNIT_SIZE = unitSize; // Нэгж хэмжээг хадгалах
        this.SCREEN_WIDTH = screenWidth; // Дэлгэцийн өргөнийг хадгалах
        this.SCREEN_HEIGHT = screenHeight; // Дэлгэцийн өндрийг хадгалах
        newLocation(); // Хоолыг санамсаргүй шинэ байршилд байрлуулах
    }

    public void newLocation() { 
        Random random = new Random(); // Санамсаргүй тоо үүсгэгч объект
        x = random.nextInt((SCREEN_WIDTH / UNIT_SIZE)) * UNIT_SIZE; // X координатыг санамсаргүй сонгох
        y = random.nextInt((SCREEN_HEIGHT / UNIT_SIZE)) * UNIT_SIZE; // Y координатыг санамсаргүй сонгох
    }

    public void draw(Graphics g) { // hooliig gui deer hargduulna
        g.setColor(Color.RED); // Хоолны өнгийг улаан болгох
        g.fillOval(x, y, UNIT_SIZE, UNIT_SIZE); // Хоолыг дугуй хэлбэртэй зурах
    }

    public int getX() { // Хоолны X координатыг авах функц
        return x;
    }

    public int getY() { // Хоолны Y координатыг авах функц
        return y;
    }
}
