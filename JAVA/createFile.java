//This is the program which create a new file in the desktop and  name of the file is LC
import java.io.*;
public class createFile {
    public static void main(String[] args){
        File f=new File("C:\\Users\\LENOVO\\OneDrive\\Desktop\\LC.txt");
    
    try{
        if(f.createNewFile()){
            System.out.println("File created successfully");
        }
        else{
            System.out.println("File already exists");
        }
    }
    catch(IOException i){
        System.out.println("Exception handled...!");
    }
    
}}
