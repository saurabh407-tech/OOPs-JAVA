//This program will create the file first name of saurah and the it will write the data of f.write

import java.io.*;
public class InFileWriter {
    public static void main(String[] args){
        try{
        FileWriter f=new FileWriter("C:\\Users\\LENOVO\\OneDrive\\Desktop\\saurabh.txt");
        try{
            f.write("Java is the best programing language in the world...!");
        }
        finally{
            f.close();
        }
        System.out.println("Data is wrote in the file successfully");
    }
    catch(IOException i){
        System.out.println(i);    }
}
    
}
