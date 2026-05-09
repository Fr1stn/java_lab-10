import java.sql.SQLOutput;

class Program {
    void main() {
        Veterinarian vet = new Veterinarian();
        Dog dog = new Dog("собака Александр", "мясо", "вольер", "Хаски");
        Cat cat = new Cat("кот Пушок", "рыба", "комната", "Гетерохромия");
        Horse horse = new Horse("лошадь Артур", "овес", "ангар", "вороная");

        vet.treatAnimal(dog);
        vet.treatAnimal(cat);
        vet.treatAnimal(horse);
    }
}
class Animal {
    String name;
    String food;
    String location;

    Animal(String name, String food, String location) {
        this.name = name;
        this.food = food;
        this.location = location;
    }

    void makeNoise() {
        System.out.println("Такое-то животное спит.");
    }

    void eat() {
        System.out.println("Животное ест что-то.");
    }

    void sleep() {
        System.out.println("Животное спит где-то.");
    }
}
class Dog extends Animal
{
    String breed;

    Dog(String name, String food, String location, String breed) {
        super(name, food, location);
        this.breed = breed;
    }

    @Override
    void makeNoise() {
        System.out.println("Собака Александр спит.");
    }

    @Override
    void eat() {
        System.out.println("Собака Александр ест мясо.");
    }

    @Override
    void sleep() {
        System.out.println("Собака Александр спит.");
    }
}
class Cat extends Animal {
    String condition;

    Cat(String name, String food, String location, String condition) {
        super(name, food, location);
        this.condition = condition;
    }

    @Override
    void makeNoise() {
        System.out.println("Кот Пушок спит.");
    }

    @Override
    void eat() {
        System.out.println("Кот Пушок ест рыбу.");
    }

    @Override
    void sleep() {
        System.out.println("Кот Пушок спит.");
    }
}
class Horse extends Animal {
    String color;

    Horse(String name, String food, String location, String color) {
        super(name, food, location);
        this.color = color;
    }

    @Override
    void makeNoise() {
        System.out.println("Лошадь Артур спит.");
    }

    @Override
    void eat() {
        System.out.println("Лошадь Артур ест овес.");
    }

    @Override
    void sleep() {
        System.out.println("Лошадь Артур спит.");
    }
}
class Veterinarian {
    void treatAnimal(Animal animal) {
        System.out.println("Животное: " + animal.name);
        System.out.println("Еда: " + animal.food);
        System.out.println("Место проживания: " + animal.location);
        System.out.println();
    }
}