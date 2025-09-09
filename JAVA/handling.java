public class handling {
    public static void main(String[] args){
        try{
            System.out.println("Main method is started");
            int a=20,b=0,c;        //put b=5
            c=a/b;
            System.out.println(c);
        }
        catch(ArithmeticException e)     //& put here Null Pointer Exception
        {
            System.out.println("can't divide by zero");
        }
        finally{
            System.out.println("I will always love my parents");
        }
        System.out.println("My name is Saurabh by birth");
    }
    
}
