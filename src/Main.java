//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Создаем объекты разных классов
        Animal dog = new Dog("Бобик");
        Animal cat = new Cat("Мурзик");

        // Демонстрация полиморфизма
        dog.makeSound();
        cat.makeSound();

        // Демонстрация инкапсуляции
        System.out.println("Создано животных: " + Animal.getCount());

        // Работа с интерфейсом
        Playable playingDog = new Dog("Шарик");
        playingDog.play();
    }
}

abstract class Animal {
    private String name;
    private static int count = 0;  // Статическое поле

    public Animal(String name) {
        this.name = name;
        count++;
    }

    // Абстрактный метод - должен быть реализован в подклассах
    public abstract void makeSound();

    // Инкапсуляция - геттер для name
    public String getName() {
        return name;
    }

    // Статический метод
    public static int getCount() {
        return count;
    }
}
class Dog extends Animal implements Playable {
    public Dog(String name) {
        super(name);
    }

    // Полиморфизм - переопределение метода
    @Override
    public void makeSound() {
        System.out.println(getName() + " говорит: Гав-гав!");
    }

    // Реализация метода интерфейса
    @Override
    public void play() {
        System.out.println(getName() + " приносит палку!");
    }
}

// Cat.java - другой наследник Animal
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    // Полиморфизм - другое поведение для того же метода
    @Override
    public void makeSound() {
        System.out.println(getName() + " говорит: Мяу-мяу!");
    }
}

// Playable.java - интерфейс
interface Playable {
    void play();
}
