class staticblock {
    public static void main(String[] args)
    {
        staticblock ref=new staticblock();
    }
    staticblock()
        {                                                 //constructor block(executed after the instance block)
            System.out.println("please share");
        }
        {                                                  //instance block(executed after static block)    
            System.out.println("please like");         
        }
        static{                                       //static block(firstly executed)
            System.out.println("ErSaurabh");
        }
    
    
}
