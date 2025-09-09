public class nestedcatch {
    public static void main(String[] args){
        try{
            System.out.println(10/0);
        }
        catch(ArithmeticException e){
            try{
                String a="SAURABH";
                System.out.println(a.toLowerCase());
            }
            catch(NullPointerException p)
            {
                System.out.println("Null point Exception");
            }
        }
    }
    
}
