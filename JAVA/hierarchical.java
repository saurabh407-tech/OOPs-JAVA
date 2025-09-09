//program of hierarchical inheritance

class A {
    void input()
    {
         System.out.println("Enter your full name");
    }
    
}
class B extends A{
    void show(){
        System.out.println("My name is Er.Saurabh Shukla");
    }
}
class C extends B{
    void disp(){
        System.out.println("My Brother name is Dr.Sachin Shukla");
    }
}
class hierarchical{
    public static void main(String[] args)
    {
        B r=new B();
        C r2=new C();
        r.input();
        r.show();
        r.input();
        r2.disp();
    }
}
