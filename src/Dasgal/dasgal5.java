package Dasgal;

class Rectangle {

    double width;
    double height;

    double talbai() {
        return width * height;
    }

    double perimeter() {
        return 2 * (width + height);
    }
}

public class dasgal5 {
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();
        r1.width = 4;
        r1.height = 5;

        Rectangle r2 = new Rectangle();
        r2.width = 3;
        r2.height = 8;

        double s1 = r1.talbai();
        double s2 = r2.talbai();

        double p1 = r1.perimeter();
        double p2 = r2.perimeter();


        System.out.print("1-r: " + r1.width + " " + r1.height);
        System.out.println(" 2-r: " + r2.width + " " + r2.height);
        System.out.println("Talbai: " + s1 + ", " + s2);
        System.out.println("Perimeter: " + p1 + ", " + p2);

        double maxTalbai= Math.max(s1, s2);

        System.out.println("Ih talbai: " + maxTalbai);
    }
}
