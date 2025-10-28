import java.util.Scanner;

class HowMany {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите строку:");
        String line = sc.nextLine().trim();

        if (line.isEmpty()) {
            System.out.println("Слов: 0");
        } else {
            // Разбиваем по пробелам (один или несколько)
            String[] words = line.split("\\s+");
            System.out.println("Слов: " + words.length);
        }
    }
}