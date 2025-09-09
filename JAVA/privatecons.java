class privatecons {
    int a; double b; String c;
    private privatecons()
    {
        a=5; b=30.67; c="Ersaurabh";
        System.out.println(a+" "+b+" "+c);
    }
    public static void main(String[] args) {
        privatecons r=new privatecons();
    }

}

//if we do like this then since it is private constructor hence it will not have access and show error

// public class defaultconstructor {
//     public static void main(String[] args)
//     {
//         A r=new A();
//         r.Disp();

//     }
    
// }
