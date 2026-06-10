class Animal {
    public void makeSound() {
        System.out.println("Животное издает звук");
    }

    public Number getAge() {
        return 0;
    }
}

class Dog extends Animal {
    // Практика #1: Перегрузка (разные параметры)
    public void makeSound(int times) {
        for (int i = 0; i < times; i++) System.out.println("Гав!");
    }

    // Практика #2: Переопределение (точная копия)
    @Override
    public void makeSound() {
        System.out.println("Собака лает");
    }

    // Ковариантность: Integer вместо Number разрешен
    @Override
    public Integer getAge() {
        return 5;
    }

    // Практика #3: Без @Override опечатка создала бы новый метод вместо переопределения
    // @Override public void makeS0und() {} // Ошибка компиляции (защита от опечаток)
}

public class Main {
    public static void main(String[] args) {
        Animal myAnimal = new Dog();
        myAnimal.makeSound(); // Динамическое связывание

        Dog myDog = new Dog();
        myDog.makeSound(2);
    }
}