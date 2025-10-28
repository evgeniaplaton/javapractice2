// Точка на плоскости
class Point {
    private double x, y;
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double getX() { return x; }
    public double getY() { return y; }
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}

// Окружность с центром в точке
class Circle {
    private Point center;
    private double radius;
    private String colour;

    public Circle(Point center, double radius, String colour) {
        this.center = center;
        this.radius = radius;
        this.colour = colour;
    }

    // Площадь круга
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return "Circle{center=" + center + ", r=" + radius + ", colour=" + colour + "}";
    }
}

// Тест: массив окружностей
class Tester {
    public static void main(String[] args) {
        Circle[] circles = {
                new Circle(new Point(0, 0), 5, "red"),
                new Circle(new Point(1, 1), 3, "blue")
        };

        System.out.println("Количество окружностей: " + circles.length);
        for (Circle c : circles) {
            System.out.println(c + " → площадь: " + String.format("%.2f", c.getArea()));
        }
    }
}