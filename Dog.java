// Собака: кличка и возраст
class Dog {
    private String name;
    private int age;

    public Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Перевод возраста в "человеческий"
    public int toHumanAge() {
        return age * 7;
    }

    @Override
    public String toString() {
        return name + " (" + age + " лет, человеческих: " + toHumanAge() + ")";
    }
}

// Питомник: массив собак
class DogKennel {
    public static void main(String[] args) {
        Dog[] dogs = {
                new Dog("Пирожок", 4),
                new Dog("Булочка", 2)
        };
        for (Dog d : dogs) {
            System.out.println(d);
        }
    }
}