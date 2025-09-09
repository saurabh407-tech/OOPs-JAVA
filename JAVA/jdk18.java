interface A{
    void a1();
    void a2();
    default void a3(){     // this methode is added afterward and called in the object b.a3() and c.a3()
        System.out.println("May or may not override in implement class");
    }

    }
class B implements A{
    public void a1(){
        System.out.println("class B a1() methode");
    }
    public void a2(){
        System.out.println("class B a2() methode");
    }
}
class C implements A{
    public void a1(){
        System.out.println("class C a1() methode");
    }
    public void a2(){
        System.out.println("class C a2() methode");
    }
}
class jdk18{
    public static void main(String[] args){
        B b=new B();
        b.a1(); b.a2(); b.a3();
        C c=new C();
        c.a1(); c.a2(); c.a3();
    }
}
