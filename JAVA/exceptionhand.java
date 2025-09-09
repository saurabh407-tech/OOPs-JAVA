//Exception handling case of try and catch

class exceptionhand {
    public static void main(String[] args) {
        System.out.println("Main method is started");

        int a = 10, b = 0, c;
        try {
            c = a / b;
            System.out.println("Value of a/b is:" + c);
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("Main method is ended");
    }
}
