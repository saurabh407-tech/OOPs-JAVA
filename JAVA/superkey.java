class A {         //super class
int a=20;
}
class B extends A{       //sub class
    int a=10;
    void show() {
        System.out.println(a);
        System.out.println(super.a);    // due to super keyword the variable a of super class will be printed
    }
}
class superkey {
    public static void main(String[] args){
        B r=new B();
        r.show();
    }
}

