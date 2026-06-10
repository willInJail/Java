import java.util.Objects;

class User {
    private String name;
    private int id;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Практика #1: Переопределение equals()
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // Проверка на идентичность ссылок
        if (obj == null || getClass() != obj.getClass()) return false; // Проверка типа

        User user = (User) obj;
        return id == user.id && Objects.equals(name, user.name); // Сравнение полей
    }

    // Всегда переопределяется вместе с equals()
    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}

public class Main {
    public static void main(String[] args) {
        User u1 = new User(1, "Иван");
        User u2 = new User(1, "Иван");

        System.out.println("Результат equals: " + u1.equals(u2)); // true
    }
}