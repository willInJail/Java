// === Практика #1 и #2 ===
// Создаем перечисление с конструктором, полями и собственным методом
enum Planet {
    MERCURY(3.30e23, 2.4397e6),
    VENUS(4.86e24, 6.0518e6),
    EARTH(5.97e24, 6.3781e6);

    // Поля для инициализации элементов
    private final double mass;   // в килограммах
    private final double radius; // в метрах

    // Конструктор для инициализации элементов перечисления
    Planet(double mass, double radius) {
        this.mass = mass;
        this.radius = radius;
    }

    // Собственный дополнительный метод для расчета силы тяжести на поверхности
    public double surfaceGravity() {
        final double G = 6.67430e-11; // гравитационная постоянная
        return G * mass / (radius * radius);
    }
}

public class Main {
    public static void main(String[] args) {

        // Демонстрация использования перечисления
        Planet myPlanet = Planet.EARTH;

        System.out.println("Выбранная планета: " + myPlanet);

        // Вызов собственного метода перечисления
        System.out.printf("Ускорение свободного падения на %s: %.2f м/с²%n",
                myPlanet, myPlanet.surfaceGravity());
    }
}