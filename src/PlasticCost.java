//A Plastic manufacturer sells plastic in different shapes like 2D sheet and 3D box.
// The cost of sheet is Rs 40/ per square ft. and the cost of box is Rs 60/ per cubic
// ft. Implement it in Java to calculate the cost of plastic as per the dimensions
// given by the user where 3D inherits from 2D.
import java.util.Scanner;
class Plastic2D {
    double length, breadth;
    double ratePerSqFt = 40.0;
    Plastic2D(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }
    double calculateArea() {
        return length * breadth;
    }
    double getSheetCost() {
        return calculateArea() * ratePerSqFt;
    }
}
class Plastic3D extends Plastic2D {
    double height;
    double ratePerCuFt = 60.0;
    Plastic3D(double length, double breadth, double height) {
        super(length, breadth);
        this.height = height;
    }
    double calculateVolume() {
        return length * breadth * height;
    }

    double getBoxCost() {
        return calculateVolume() * ratePerCuFt;
    }
}
public class PlasticCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Plastic Cost Calculator");
        System.out.print("Enter length and breadth of the sheet (ft): ");
        double l = sc.nextDouble();
        double b = sc.nextDouble();
        Plastic2D sheet = new Plastic2D(l, b);
        System.out.println("Cost of 2D Sheet: Rs " + sheet.getSheetCost());
        System.out.print("\nEnter length, breadth, and height of the box (ft): ");
        double l3 = sc.nextDouble();
        double b3 = sc.nextDouble();
        double h3 = sc.nextDouble();
        Plastic3D box = new Plastic3D(l3, b3, h3);
        System.out.println("Cost of 3D Box: Rs " + box.getBoxCost());
        sc.close();
    }
}