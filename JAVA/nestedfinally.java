public class nestedfinally {
    public static void main(String[] args){
        try{
            String str="ANKIT";
            System.out.println(str.toLowerCase());
        }
        catch(Exception e){
            System.out.println(e);
        }
        finally{
            try{
                System.out.println(10/0);
            }
            catch(ArithmeticException p){
                System.out.println("arithmatic exception");
            }
            finally{
                System.out.println("My nme is Saurabh Shukla ");
            }
        }
    }
    
}
