import javax.swing.*; // GUI (График интерфейс)

public class GameController { 
    public static void main(String[] args) {
        
        JFrame frame = new JFrame("Snake Game"); // JFrame цонх үүсгэж, нэрийг "Snake Game" гэж өгнө
        GamePanel panel = new GamePanel(); // Тоглоомын самбар (GamePanel) үүсгэж, тоглоомын дүрслэл болон логикыг агуулна

        frame.add(panel); // GamePanel-ийг JFrame дотор нэмэх
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Хаах товчийг дарахад програмыг зогсоох
        frame.pack(); // JFrame-ийн хэмжээг GamePanel-ийн хэмжээнд тохируулах
        frame.setVisible(true); // Цонхыг харагддаг болгох
        frame.setLocationRelativeTo(null); // Цонхыг дэлгэцийн төвд байрлуулах
    }
}
