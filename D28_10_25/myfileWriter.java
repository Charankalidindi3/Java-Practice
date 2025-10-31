package D28_10_25;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class myfileWriter {
    public static void main(String[] args) {
        // FileWriter fw = new FileWriter("new.txt");
        Scanner sc = new Scanner(System.in);
        // sc.nextLine();
        String input = sc.nextLine();
        try{
            FileWriter fw = new FileWriter("new.txt",true);
            // while (true) {
            //     fw..
                
            // }

            fw.write(input);
            fw.close();

        }
        catch(IOException e){
            // e.printStackTrace();
            System.out.println(e.getMessage());
        }

    }
    
}
