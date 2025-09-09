public class Multipletrycatch {
    public static void main(String[] args){
        try{
            int a=10, b=0, c;
            c=a/b;
            System.out.println(c);
        }
        catch(ArithmeticException e){
            System.out.println("Can't print c aas you can't divide by zero");
        }
        try{
            int arr[]={1,6,2,9,20};
            System.out.println(arr[3]);
        }
        catch(ArrayIndexOutOfBoundsException p){
            System.out.println("array index is not available");

        }
    }
    
}
