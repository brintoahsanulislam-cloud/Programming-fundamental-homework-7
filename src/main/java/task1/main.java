package task1;
public class main {

    public static void main(String[] args) {

        // Creating two Point objects
        Point point1 = new Point(5, 3);
        Point point2 = new Point(10, 8);

        // Testing toString()
        System.out.println("Point 1: " + point1);
        System.out.println("Point 2: " + point2);

        // Testing getters
        System.out.println("X: " + point1.getX());
        System.out.println("Y: " + point1.getY());

        // Testing distanceFromOrigin()
        System.out.printf("Distance from origin: %.2f%n",
                point1.distanceFromOrigin());

        // Testing translate()
        point1.translate(2, 1);
        System.out.println("After translation: " + point1);

        // Testing distance()
        System.out.printf("Distance between points: %.2f%n",
                point1.distance(point2));

        // Testing setters
        point1.setX(4);
        point1.setY(6);
        System.out.println("After setters: " + point1);

        // Testing setLocation()
        point1.setLocation(3, 4);
        System.out.println("New location: " + point1);
    }
}