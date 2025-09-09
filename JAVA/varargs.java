//program is of var-arg methode in this we need not to create the function again and again once the 
//function is created and call the function once and pass the different parameters as per the requirement..

class A{
    void add(int...a){
        int sum=0;
        for(int X:a){
            sum=sum+X;
        }
        System.out.println("Sum of the two number is:"+sum);
    }
}
class varargs{
    public static void main(String[] args){
        A r=new A();
        r.add(); r.add(10); r.add(10,20); r.add(10,20,30);
    }
}
