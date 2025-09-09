interface A{
    void show();
}
interface B {
    void show();
}
interface C{
    void Disp();
}
class multipleinheritanceinterface implements A,B{
    public void show(){
        System.out.println("Interface A");
    }
    public void Disp(){
        System.out.println("This is display methode");
    }
    public static void main(String[] args){
        multipleinheritanceinterface m=new multipleinheritanceinterface();
        m.show();
        m.Disp();
    }
}
