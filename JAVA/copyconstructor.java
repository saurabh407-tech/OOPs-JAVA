class A
{  int a; String b;
    A()
    {
        a=10; b="learncoding";
        System.out.println(a+" "+b);
    }
   A(A ref)
   {
    a=ref.a;
    b=ref.b;
    System.out.println(a+" "+b);

   }

}
class copyconstructor
{
    public static void main(String[] args) {
        A r=new A();
        A r2=new A(r);
    }
}
// code of copy constructor by use of the parametric constructor

// class A
// {  int a; String b;
//     A(int x,String y)
//     {
//        a=x; b=y;
//        System.out.println(a+" "+b);
//     }
//    A(A ref)
//    {
//     a=ref.a;
//     b=ref.b;
//     System.out.println(a+" "+b);

//    }

// }
// class copyconstructor
// {
//     public static void main(String[] args) {
//         A r=new A(100,"Ersaurabh");
//         A r2=new A(r);
//     }
// }