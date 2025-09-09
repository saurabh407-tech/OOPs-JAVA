//program about default constructor

class A{
int a; boolean c;
A(){
    a=10; c=true;
}

    void Disp()
    {
        System.out.print(a+" "+c);
    }
}

public class defaultconstructor {
    public static void main(String[] args)
    {
        A r=new A();
        r.Disp();

    }
    
}
