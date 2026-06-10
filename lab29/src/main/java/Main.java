import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

class Parent {
    public void oldMethod() {}
}

class Child extends Parent {
    // практика 1 override проверяет что метод реально переопределен
    @Override
    public void oldMethod() {
        System.out.println("метод переопределен");
    }

    // практика 1 deprecated отмечает что метод устарел
    @Deprecated
    public void badMethod() {
        System.out.println("этот метод устарел");
    }

    @SuppressWarnings("deprecation")
    public void test() {
        // xпрактика 1 suppresswarnings глушит предупреждения компилятора об устаревшем методе
        badMethod();
    }
}

// создание кастомной аннотации для демонстрации
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME) // нужна чтобы аннотация была видна при работе программы
@interface BaseAction {
    int level();
}

@BaseAction(level = 2)
class Base {
    public void doAction() {
        Class clazz = Base.class;
        BaseAction action = (BaseAction) clazz.getAnnotation(BaseAction.class);
        System.out.println(action.level());
    }
}

public class Main {
    public static void main(String[] args) {
        Child child = new Child();
        child.test();

        Base base = new Base();
        base.doAction();
    }
}