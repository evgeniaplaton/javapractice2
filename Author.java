// Класс автора: имя, email, пол
class Author {
    private String name;
    private String email;
    private char gender;

    public Author(String name, String email, char gender) {
        this.name = name;
        this.email = email;
        this.gender = gender;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public char getGender() { return gender; }

    @Override
    public String toString() {
        return "Author[name=" + name + ", email=" + email + ", gender=" + gender + "]";
    }
}

// Тест автора
class TestAuthor {
    public static void main(String[] args) {
        Author a = new Author("Михаил Лермонтов", "mihail@war.ru", 'M');
        System.out.println(a);
        a.setEmail("newmihail@peace.ru");
        System.out.println("Новый email: " + a.getEmail());
    }
}