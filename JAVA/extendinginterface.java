interface Saurabh{
    void add();
}
interface Adarsh extends Saurabh{
    void sub();
}
class Dhruv implements Adarsh{
    public void add(){
        int a=10, b=15, c;
        c=a+b;
        System.out.println("addition of a and b is: "+c);
    }
    public void sub(){
        int a=20, b=5,c;
        c=a-b;
        System.out.println("Substraction of a and b is: "+c);
    }

    }
class extendinginterface{
    public static void main(String[] args){
        Adarsh r=new Dhruv();
        r.add(); r.sub();
    }
}
