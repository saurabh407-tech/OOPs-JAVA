//program of interface 

import java.util.Scanner;
interface client{
    void input();
    void output();
}
class interfacep implements client{
    String name; double sal;
    public void input(){
        Scanner r=new Scanner(System.in);
        System.out.println("Enter username:");
        name=r.nextLine();
        System.out.println("Enter salary:");
        sal=r.nextDouble();
    }
    public void output(){
        System.out.println(name+" "+sal);
    }
    public static void main(String[] args){
        client c=new interfacep();
        c.input(); c.output();
    }
}
