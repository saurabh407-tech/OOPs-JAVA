class thiskey
{
    void show(){
        System.out.println(this);
    }
    public static void main(String[] args) {
        thiskey r=new thiskey();
        System.out.println(r);
        r.show();
    }

    
}
