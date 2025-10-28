import java.util.*;

class Computer {
    private String model, brand;
    private double price;

    public Computer(String model, String brand, double price) {
        this.model = model;
        this.brand = brand;
        this.price = price;
    }

    public String getModel() { return model; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return brand + " " + model + " (" + price + " руб.)";
    }
}

class Shop {
    private List<Computer> computers = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Добавление нового компьютера
    public void addComputer() {
        System.out.print("Модель: ");
        String m = sc.nextLine();
        System.out.print("Бренд: ");
        String b = sc.nextLine();
        System.out.print("Цена: ");
        double p = sc.nextDouble();
        sc.nextLine(); // очищаем буфер после nextDouble()

        computers.add(new Computer(m, b, p));
    }

    // Удаление по модели
    public void removeComputer() {
        System.out.print("Модель для удаления: ");
        String model = sc.nextLine();
        boolean removed = computers.removeIf(c -> c.getModel().equals(model));
        System.out.println(removed ? "Удалено" : "Не найдено");
    }

    // Поиск по модели
    public void findComputer() {
        System.out.print("Модель для поиска: ");
        String model = sc.nextLine();
        computers.stream()
                .filter(c -> c.getModel().equals(model))
                .findFirst()
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Не найдено")
                );
    }

    // Основное меню
    public void run() {
        while (true) {
            System.out.println("\n1. Добавить\n2. Удалить\n3. Найти\n4. Выход");
            int choice = sc.nextInt();
            sc.nextLine(); // очищаем буфер

            switch (choice) {
                case 1: addComputer(); break;
                case 2: removeComputer(); break;
                case 3: findComputer(); break;
                case 4: return;
            }
        }
    }
}

class TestShop {
    public static void main(String[] args) {
        new Shop().run();
    }
}