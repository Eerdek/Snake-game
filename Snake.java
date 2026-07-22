import java.awt.*; 
import java.util.ArrayList; 
public class Snake { 
    private ArrayList<Point> body; //mogoin ih biyiig hadgalh saw
    private final int UNIT_SIZE; //(могойн нэг хэсгийн хэмжээ)
    private char direction = 'R'; //Эхлэх чиглэл: Баруун

    public Snake(int startX, int startY, int unitSize) { 
        this.UNIT_SIZE = unitSize; // Нэгж хэмжээг хадгалах
        body = new ArrayList<>(); // Их биеийн жагсаалтыг үүсгэх
        body.add(new Point(startX, startY)); // Толгойг нэмэх
        body.add(new Point(startX - unitSize, startY)); // Их биеийг нэмэх
        body.add(new Point(startX - 2 * unitSize, startY)); // Их биеийг нэмэх
    }

    public void move() { // Могойг хөдөлгөх функц
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, new Point(body.get(i - 1))); // biyiig hudulguh
        }
        Point head = body.get(0);
        switch (direction) { // Одоогийн чиглэлийн дагуу толгойг хөдөлгөх
            case 'U' -> body.set(0, new Point(head.x, head.y - UNIT_SIZE));
            case 'D' -> body.set(0, new Point(head.x, head.y + UNIT_SIZE));
            case 'L' -> body.set(0, new Point(head.x - UNIT_SIZE, head.y));
            case 'R' -> body.set(0, new Point(head.x + UNIT_SIZE, head.y));
        }
    }

    public void grow() { // mogoin hemjee nemeh func
        body.add(new Point(body.get(body.size() - 1))); // Сүүл хэсэгт нэг шинэ хэсэг нэмэх
    }

    public void draw(Graphics g) { // Могойг дэлгэц дээр зурах функц
        for (int i = 0; i < body.size(); i++) {
            if (i == 0) {
                g.setColor(Color.GREEN); // Толгойны өнгийг ногоон болгох
            } else {
                g.setColor(new Color(45, 180, 0)); // Их биеийн өнгийг өөрлөх
            }
            g.fillRect(body.get(i).x, body.get(i).y, UNIT_SIZE, UNIT_SIZE); // Могойн хэсгүүдийг зурж харуулах
        }
    }

    public boolean checkCollision() { // Могой өөртөө мөргөсөн эсэхийг шалгах
        Point head = body.get(0);
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true; // Өөрийн биедээ мөргөсөн бол үнэн утга буцаах
            }
        }
        return false; // Мөргөлдөөгүй бол худал утга буцаах
    }

    public Point getHead() { // Могойн толгойн байршлыг авах
        return body.get(0);
    }

    public ArrayList<Point> getBody() { // Могойн бүх биеийн хэсгүүдийг авах
        return body;
    }

    public void setDirection(char direction) { // Чиглэлийг өөрчлөх функц
        this.direction = direction;
    }

    public char getDirection() { // Одоогийн чиглэлийг авах функц
        return direction;
    }
}
