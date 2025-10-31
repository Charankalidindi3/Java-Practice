package D28_10_25;

import java.io.File;
import java.io.FileReader;

import D08_10_25.removeDuplicates;

public class myfileReader {
    // File myf = new File("new.txt");
    public static void main(String[] args) {
        File myf = new File("new.txt");
        // if(myf){
        // System.out.println(myf.listRoots());
        // }
        // System.out.println(myf.getName());
        // System.out.println(myf.);
        // if(myf.canRead()){
        //     // System.out.println(myf.length());\
        //     System.out.println(myf);

        //     // FileReader ff= new FileReader("new.txt");
        //     // System.out.println(ff);
        // }

        try{
            FileReader ff= new FileReader("new.txt");
            // System.out.println(ff.toString());
            // System.out.println(ff.);
            int word;
            while ((word=ff.read())!=-1) {
                System.out.print((char)word);
                
            }
            ff.close();
        }
        catch(Exception e){
            System.out.println("FILE NOT FOUND !");
        }
    }
    
}
