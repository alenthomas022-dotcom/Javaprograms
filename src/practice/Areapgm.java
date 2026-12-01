package practice;
class AreaPgm {

    int a = 10;
    int b = 5;

    public static void main(String[] args) {

        AreaPgm obj = new AreaPgm();

        obj.triangle();

        obj.circle(5);

        int c = obj.rectangle();
        System.out.println(c);

        int d = obj.square(5);
        System.out.println(d);
    }

    // Without parameter + Without return
    public void triangle() {

        double area = 0.5 * a * b;
        System.out.println(area);
    }

    // With parameter + Without return
    public void circle(int r) {

        double area = 3.14 * r * r;
        System.out.println(area);
    }

    // Without parameter + With return
    public int rectangle() {

        int area = a * b;
        return area;
    }

    // With parameter + With return
    public int square(int a) {

        int area = a * a;
        return area;
    }
}