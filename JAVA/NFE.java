public class NFE {
    public static void main(String[] args){
        System.out.println("Main method started");
        {
            String str="saurabh";
            try{
                int a=Integer.parseInt(str);
                System.out.println(a);
            }
            catch(Exception n){
                System.out.println("String"+" "+str+" "+"cant be converted into Integer");

            }
            System.out.println("Main methode is ended");
        }
    }
    
}
