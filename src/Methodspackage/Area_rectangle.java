package Methodspackage;
class Area {

    // 1. With parameter + With return
    double triangle(int base, int height) {
        return 0.5 * base * height;
    }

    // 2. Without parameter + With return
    double circle() {
        int radius = 5;
        return 3.14 * radius * radius;
    }

    // 3. With parameter + Without return
    void rectangle(int length, int breadth) {
        int area = length * breadth;
        System.out.println("Area of Rectangle = " + area);
    }

    // 4. Without parameter + Without return
    void square() {
        int side = 5;
        int area = side * side;
        System.out.println("Area of Square = " + area);
    }

    public static void main(String[] args) {

        Area a = new Area();

        double result = a.triangle(10, 5);
        System.out.println("Area of Triangle = " + result);

        result = a.circle();
        System.out.println("Area of Circle = " + result);

        a.rectangle(10, 5);

        a.square();
    }
}
