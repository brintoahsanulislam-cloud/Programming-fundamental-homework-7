package task1;

public class Point {

    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }


    public double distanceFromOrigin() {
        return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
    }

    public void translate(int dx, int dy) {
        x = x + dx;
        y = y + dy;
    }

    @Override
    public String toString() {
        return "[" + x + ";" + y + "]";
    }


    public double distance(Point p) {
        double dx = (double) x - p.x;
        double dy = (double) y - p.y;

        return Math.sqrt(dx * dx + dy * dy);
    }


    public void setLocation(int x, int y) {
        this.x = x;
        this.y = y;
    }
}