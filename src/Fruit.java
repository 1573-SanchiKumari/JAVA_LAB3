//Write a program in Java having three classes Fruit, Banana and Cherry. Class Banana and
// Cherry are inherited from class Fruit and each class have their own member
// function show() .

class Apple {
    void show() {
        System.out.println("Inside Apple class: This is the parent fruit.");
    }
}
class Banana extends Apple {
    void show() {
        System.out.println("Inside Banana class: I am inherited from Apple.");
    }
}
class Cherry extends Apple {
    void show() {
        System.out.println("Inside Cherry class: I am also inherited from Apple.");
    }
}
public class Fruit {
    public static void main(String[] args) {
        Apple myApple = new Apple();
        Banana myBanana = new Banana();
        Cherry myCherry = new Cherry();
        myApple.show();
        myBanana.show();
        myCherry.show();
    }
}