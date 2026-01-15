//Write a class Account containing acc_no, balance as data members and two
// methods as input() for taking input from user and disp() method to display
// the details. Create a subclass Person which has name and aadhar_no as extra
//data members and override disp() function. Write the complete program to take
// and print details of three persons.import java.util.Scanner;

class Account {
    int acc_no;
    double balance;
    void input(Scanner sc) {
        System.out.print("Enter Account Number: ");
        acc_no = sc.nextInt();
        System.out.print("Enter Balance: ");
        balance = sc.nextDouble();
    }
    void disp() {
        System.out.println("Account Number: " + acc_no);
        System.out.println("Balance: Rs " + balance);
    }
}
class Person extends Account {
    String name;
    long aadhar_no;
    void input(Scanner sc) {
        super.input(sc);
        sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Aadhar Number: ");
        aadhar_no = sc.nextLong();
    }
    void disp() {
        System.out.println("Name: " + name);
        System.out.println("Aadhar: " + aadhar_no);
        super.disp();
    }
}
public class Details{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Person[] people = new Person[3];
        for (int i = 0; i < 2; i++) {
            System.out.println("\n Entering details for Person " + (i + 1) );
            people[i] = new Person();
            people[i].input(sc);
        }
        System.out.println("\n\nDisplaying All Person Details");
        for (int i = 0; i < 2; i++) {
            people[i].disp();
        }
        sc.close();
    }
}