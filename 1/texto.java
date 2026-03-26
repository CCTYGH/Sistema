import java.io.FileWriter;
import java.io.IOException;

public class texto {  
  public static void main(String[] args) {  
for (int i = 0; i < 60; i++) {
    
    try {  
      FileWriter myWriter = new FileWriter("porratesuda" + i +".txt");
      myWriter.write("se fudei" + i);
      myWriter.close();
      System.out.println("mostre o buda"+ i+ ".the file.");
    } catch (IOException e) {
      System.out.println("gays." +i);
      e.printStackTrace();
    } 
  }
  }
}