class Circle2 {
    private double x, y, radius;
    private String colour;

    public Circle2(double x, double y, double radius, String colour) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.colour = colour;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getLength() {
        return 2 * Math.PI * radius;
    }

    public boolean isLargerThan(Circle2 other) {
        return this.radius > other.radius;
    }

    @Override
    public String toString() {
        return "Circle[x=" + x + ", y=" + y + ", r=" + radius + ", colour=" + colour + "]";
    }
}

class CircleTest {
    public static void main(String[] args) {
        Circle2 c1 = new Circle2(0, 0, 7, "yellow");
        Circle2 c2 = new Circle2(0, 0, 2, "blue");
        System.out.println(c1 + " → площадь: " + c1.getArea());
        System.out.println("c1 больше c2? " + c1.isLargerThan(c2));
    }
}