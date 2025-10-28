class Book {
    private String title, author;
    private int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public int getYear() { return year; }
    public String getTitle() { return title; }

    @Override
    public String toString() {
        return "\"" + title + "\" (" + year + ") by " + author;
    }
}

class Bookshelf {
    private Book[] books;
    private int count;

    public Bookshelf(int size) {
        books = new Book[size];
        count = 0;
    }

    public void add(Book b) {
        if (count < books.length) books[count++] = b;
    }

    public Book getEarliest() {
        return getBookByYear(true);
    }

    public Book getLatest() {
        return getBookByYear(false);
    }

    private Book getBookByYear(boolean earliest) {
        if (count == 0) return null;
        Book best = books[0];
        for (int i = 1; i < count; i++) {
            boolean cond = earliest ? books[i].getYear() < best.getYear() : books[i].getYear() > best.getYear();
            if (cond) best = books[i];
        }
        return best;
    }

    public void sort() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (books[i].getYear() > books[j].getYear()) {
                    Book tmp = books[i];
                    books[i] = books[j];
                    books[j] = tmp;
                }
            }
        }
    }

    public void print() {
        for (int i = 0; i < count; i++) System.out.println(books[i]);
    }
}

class BookTest {
    public static void main(String[] args) {
        Bookshelf shelf = new Bookshelf(3);
        shelf.add(new Book("1984", "Оруэлл", 1949));
        shelf.add(new Book("Гарри Поттер", "Роулинг", 1997));
        shelf.add(new Book("Мастер", "Булгаков", 1967));

        System.out.println("Вышла раньше: " + shelf.getEarliest());
        System.out.println("Вышла позже: " + shelf.getLatest());
        shelf.sort();
        System.out.println("\nПосле сортировки:");
        shelf.print();
    }
}