// This program will print the information about the file if it exists i.e like you can write  in file or not and you can read or not etc.

import java.io.*;
public class fileinfo {
    public static void main(String[] args){
        File f=new File("C:\\Users\\LENOVO\\OneDrive\\Desktop\\LC.txt");
        if(f.exists()){
            System.out.println("File name is: "+f.getName());
            System.out.println("File Location is: "+f.getAbsolutePath());
            System.out.println("File Writable: "+f.canWrite());
            System.out.println("File Readable: "+f.canRead());
            System.out.println("File size: "+f.length());
        }
        else{
            System.out.println("File does not exist");
        }
    }
    
}
