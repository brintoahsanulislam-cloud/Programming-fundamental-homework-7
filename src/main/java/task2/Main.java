package task2;

import task1.Point;

public class Main {

    public static void main(String[] args) {

        // Creating two Point objects
        Point start = new Point(0, 0);
        Point end = new Point(3, 4);

        // Testing default constructor
        Line line1 = new Line();
        System.out.println("Default line: " + line1);

        // Testing parameterized constructor
        Line line2 = new Line(start, end);
        System.out.println("Line 2: " + line2);

        // Testing length()
        System.out.printf("Line length: %.2f%n",
                line2.length());

        // Testing getters
        System.out.println("Starting point: " + line2.getP1());
        System.out.println("Ending point: " + line2.getP2());

        // Testing setters
        line2.setP1(new Point(2, 3));
        line2.setP2(new Point(8, 11));

        System.out.println("Updated line: " + line2);

        // Testing updated line length
        System.out.printf("Updated line length: %.2f%n",
                line2.length());
    }
}