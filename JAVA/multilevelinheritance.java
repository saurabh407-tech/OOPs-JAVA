// Class A - Base class
class A {
    int a, b, c;

    void add() {
        a = 10;
        b = 20;
        c = a + b;
        System.out.println("Sum of a & b is: " + c);
    }

    void sub() {
        a = 200;
        b = 20;
        c = a - b;
        System.out.println("Difference of a & b is: " + c);
    }
}

// Class B inherits from A
class B extends A {
    void mul() {
        a = 5;
        b = 6;
        c = a * b;
        System.out.println("Multiplication of a & b is: " + c);
    }

    void div() {
        a = 20;
        b = 10;
        c = a / b;
        System.out.println("Division of a & b is: " + c);
    }
}

// Class C inherits from B (multilevel)
class C extends B {
    void rem() {
        a = 10;
        b = 3;
        c = a % b;
        System.out.println("Remainder of a & b is: " + c);
    }
}

// This is the main class (same name as file)
public class multilevelinheritance {
    public static void main(String[] args) {
        C r = new C();  // Create object of most derived class
        r.add();
        r.sub();
        r.mul();
        r.div();
        r.rem();
    }
}
