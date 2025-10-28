class ReverseArray {
    public static void main(String[] args) {
        String[] arr = {"a", "b", "c", "d", "e"};
        System.out.println("Было: " + java.util.Arrays.toString(arr));

        // Меняем местами симметричные элементы
        for (int i = 0; i < arr.length / 2; i++) {
            String tmp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = tmp;
        }

        System.out.println("Стало: " + java.util.Arrays.toString(arr));
    }
}