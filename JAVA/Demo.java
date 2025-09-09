class Demo {
    public static void display() throws InterruptedException {
        for(int i=0; i<=10; i++){
            System.out.println(i);
            Thread.sleep(1000);
        }

    }
    public static void main(String[] args) throws InterruptedException{
    //    try{                                                                 // you can also do it by try catch methode
        display();
   //    }
    //    catch(Exception e){
    //        System.out.println("Not possible");
 //       }
        System.out.println("Main methode ended");

    }
    
}
