import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
enum Level{
    HIGH,
    MEDIUM,
    LOW;

}
public class Main {
    public static void main(String[] args) {

        while (true){
            System.out.println("---------------------");
            System.out.println("Enter your level");
            System.out.println("---------------------\n");
            Scanner input = new Scanner(System.in);
            Level value = Level.HIGH;

            String userInput = input.nextLine();
              if(userInput.equals("HIGH") || userInput.equals("high")){
                  value = Level.HIGH;
              }else if(userInput.equals("MEDIUM") || userInput.equals("medium")){
                  value = Level.MEDIUM;
              }else if(userInput.equals("LOW") || userInput.equals("low")){
                  value = Level.LOW;
              }else if(userInput.equals("EXIT") || userInput.equals("exit")){
                  break;
              }else{
                  break;
              }
                   switch (value) {
                       case HIGH:
                           System.out.println("the level is high.");
                           break;
                       case MEDIUM:
                           System.out.println("the level is medium.");
                           break;
                       case LOW:
                           System.out.println("the level is low.");
                           break;


                   }

        }

    }
}