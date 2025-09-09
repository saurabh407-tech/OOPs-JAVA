import java.io.*;
public class filereader{
    public static void main(String[] args) throws IOException{
        FileReader r=new FileReader("C:\\Users\\LENOVO\\OneDrive\\Desktop\\saurabh.txt");
        
          
                int i;
                while((i=r.read())!=-1){
                    System.out.print((char)i);
                }
        
                r.close();
            }
        
            }


