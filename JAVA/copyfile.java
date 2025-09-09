//program to copy the data from one file to other file by creating it..
import java.io.*;
public class copyfile {
    public static void main(String[] args) throws IOException{
        FileInputStream r=new FileInputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\saurabh.txt");

        FileOutputStream w=new FileOutputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\sachin.txt");
        int i;
        while((i=r.read())!=-1){
          w.write((char)i);         //ye write karega w wali file me r wali file ka data means saurabh file ka data sachin ki new file banegi aur usme copy ho jayega..
        }
        System.out.println("Data copied Successfully...!");
    }
    
}
