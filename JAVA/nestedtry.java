public class nestedtry {
    public static void main(String[] args){
        try{
           int a=20, b=0, c;              // agar pahla try execute ho gya to next try ko check karega otherwise pahla agar exception show kar diya to
                                           // pahle try ka catch block execute kar jayega bas aur terminate ho jayega
            c=a/b;
            System.out.println(c);
            try{
                String str="null";
                System.out.println(str.toUpperCase());
            }
            catch(Exception e){
                System.out.println("Null point exception");
            }
        }
        catch(Exception p){
            System.out.println("Arithmetic Exception is showing");
        }
    }
    
}
