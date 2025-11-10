import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SalesReader {
 public void readFromFile(String filePath){
     List<String> SalesData = new ArrayList<String>();
     try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
         String line;
         while ((line = br.readLine()) != null) {
            SalesData.add(line);
             System.out.println(line);
         }
     } catch (IOException e) {
         System.out.println("Error reading file.");
     }
 }

}

