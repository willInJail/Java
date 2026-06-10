import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Пример использования
        Rectangle rect = new Rectangle();
        rect.setWidth(5);
        rect.setHeight(10);
        System.out.println("Площадь прямоугольника: " + rect.getArea());

        Square sq = new Square();
        sq.setWidth(5);
        System.out.println("Площадь квадрата: " + sq.getArea());
    }
}

class Rectangle {
    protected int width;
    protected int height;

    public void setWidth(int width) { this.width = width; }
    public void setHeight(int height) { this.height = height; }
    public int getArea() { return width * height; }
}

class Square extends Rectangle {
    @Override
    public void setWidth(int width) {
        this.width = width;
        this.height = width;
    }

    @Override
    public void setHeight(int height) {
        this.width = height;
        this.height = height;
    }
}