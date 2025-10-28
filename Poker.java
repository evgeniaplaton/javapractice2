import java.util.*;

class Poker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Количество игроков (≤10): ");
        int n = sc.nextInt();
        if (n < 1 || n > 10) return;

        String[] suits = {"♠", "♥", "♦", "♣"};
        String[] ranks = {"2","3","4","5","6","7","8","9","10","J","Q","K","A"};

        List<String> deck = new ArrayList<>();
        for (String s : suits)
            for (String r : ranks)
                deck.add(r + s);

        Collections.shuffle(deck);

        for (int i = 0; i < n; i++) {
            System.out.println("Игрок " + (i + 1) + ":");
            for (int j = 0; j < 5; j++) {
                System.out.println(deck.get(i * 5 + j));
            }
            System.out.println(); // пустая строка между игроками
        }
    }
}