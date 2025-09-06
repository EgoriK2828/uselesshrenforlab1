public class Bird extends Animal implements Playable {
    public Bird(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " говорит: Чик-чирик!");
    }

    @Override
    public void play() {
        System.out.println(getName() + " летает по кругу!");
    }

    // Новый метод, специфичный для Bird
    public void fly() {
        System.out.println(getName() + " летит в небо!");
    }
}
//комментарий чтобы хоть что-то поменялось