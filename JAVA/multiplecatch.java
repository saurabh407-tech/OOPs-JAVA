public class multiplecatch {
    public static void main(String[] args){
        try{
            int a=10, b=2, c;                            // try ka shuru se statement execute hona chalu hoga agar statement1 me Exception nhi hai to wo print ho jayega aur jis statement me Exception mila 
                                                        // usi ka catch block execute hokar terminate ho jayega
            c=a/b;
            System.out.println(c);
            int arr[]={1,5,6,9};
            System.out.println(arr[2]);
            String str=null;
            System.out.println(str.toUpperCase());
        }
        catch(ArrayIndexOutOfBoundsException p){
            System.out.println("Array Exception");
        }
        catch(ArithmeticException q){
            System.out.println("Arithmetic Exception");
        }
        catch(NullPointerException r){
            System.out.println("Null Pointer Exception");
        }
    }
    
}
