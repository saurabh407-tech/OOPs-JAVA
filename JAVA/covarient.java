class A{
    A show(){
        System.out.println("My name is Saurabh Shukla");
        return this;
    }
}
class B extends A{
    @Override
    B show(){
        System.out.println("I m doing btech from Abesit");
        return this;
    }
}
class covarient{
    public static void main(String[] args){
        B b=new B();
        b.show();
    }
}
