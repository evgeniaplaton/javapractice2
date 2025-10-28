// Моделирует мяч с координатами (x, y)
class Ball {
    private float x = 0.0f, y = 0.0f;

    public Ball() {}
    public Ball(float x, float y) {
        this.x = x;
        this.y = y;
    }

    // Геттеры и сеттеры
    public float getX() { return x; }
    public void setX(float x) { this.x = x; }
    public float getY() { return y; }
    public void setY(float y) { this.y = y; }
    public void setXY(float x, float y) {
        this.x = x;
        this.y = y;
    }

    // Перемещение на (xDisp, yDisp)
    public void move(float xDisp, float yDisp) {
        this.x += xDisp;
        this.y += yDisp;
    }

    @Override
    public String toString() {
        return "Ball[x=" + x + ", y=" + y + "]";
    }
}

class TestBall {
    public static void main(String[] args) {
        Ball b = new Ball(1, 2);
        System.out.println(b);
        b.move(3, -1);
        System.out.println("Move: " + b);
    }
}