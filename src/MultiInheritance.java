// Illustrate the execution of constructors in multi-level  inheritance with three
// Java classes – plate(length, width), box(length, width, height), wood box (length,
// width, height, thick) where box inherits from plate and woodbox inherits from box
// class. Each class has constructor where dimensions are taken from user.

import java.util.Scanner;
class Plate {
    double length, width;
    Plate(double length, double width) {
        System.out.println("Executing Plate (Grandparent) Constructor");
        this.length = length;
        this.width = width;
    }
}
class Box extends Plate {
    double height;
    Box(double length, double width, double height) {
        super(length, width);
        System.out.println("Executing Box (Parent) Constructor");
        this.height = height;
    }
}
class WoodBox extends Box {
    double thick;
    WoodBox(double length, double width, double height, double thick) {
        super(length, width, height);
        System.out.println("Executing WoodBox (Child) Constructor");
        this.thick = thick;
    }
    void displayDimensions() {
        System.out.println("\nFinal Dimensions");
        System.out.println("Length: " + length + ", Width: " + width +
                ", Height: " + height + ", Thickness: " + thick);
    }
}
public class MultiInheritance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Length, Width, Height, and Thickness: ");
        double l = sc.nextDouble();
        double w = sc.nextDouble();
        double h = sc.nextDouble();
        double t = sc.nextDouble();
        System.out.println("\nStarting Object Creation");
        WoodBox myWoodBox = new WoodBox(l, w, h, t);
        myWoodBox.displayDimensions();
        sc.close();
    }
}