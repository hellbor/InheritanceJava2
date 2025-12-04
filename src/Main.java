public class Main {
    public static void main(String[] args) {
        Animal [] animals = new Animal[4];
        animals[0] = new Dog("Шарик");
        animals[1] = new Cat("Мурка");
        animals[2] = new Dog("Знайка");
        animals[3] = new Cat("Соня");

        for (Animal animal : animals) {
            animal.info();
            animal.sound();
            System.out.println();
        }
    }
}
