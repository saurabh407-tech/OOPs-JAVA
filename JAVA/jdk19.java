interface A{
    default void call(){
        add(10,20);
    } 
        private void add(int x,int y){
            System.out.println("Addition of the two number is: "+(x+y));
        }
    }

class B implements A{
    public void sub(int x,int y){
        System.out.println("Substraction of two number is:"+(x-y));
    }
}
class jdk19{
    public static void main(String[] args){
    B b=new B();
    b.call(); b.sub(200,100);
}
}
