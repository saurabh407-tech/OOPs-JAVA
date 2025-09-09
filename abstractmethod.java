abstract class programming{
    public abstract void Developer();
}
class HTML extends programming{
    public void Developer(){
        System.out.println("Tim Berner lee");
    }
}
class java extends programming{
    public void Developer(){
        System.out.println("James Gosling");
    }
}
class abstractmethod{
    public static void main(String[] args){
        HTML h=new HTML();
        h.Developer();
        java j=new java();
        j.Developer();
    }
}
