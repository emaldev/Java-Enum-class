import java.util.Scanner;

enum Season{
    SPRING,
    SUMMER,
    AUTUMN,
    WINTER;
}

public class Main2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        while (true) {


            System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++");
            System.out.println("<<::>> What is your Fovrite Season :");
            System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++\n");
            Season myseason = Season.SPRING;


            String seasonName = input.nextLine();

            if (seasonName.equals("SPRING") || seasonName.equals("spring")) {
                myseason = Season.SPRING;
            } else if (seasonName.equals("SUMMER") || seasonName.equals("summer")) {
                myseason = Season.SUMMER;
            } else if (seasonName.equals("AUTUMN") || seasonName.equals("autumn")) {
                myseason = Season.AUTUMN;

            } else if (seasonName.equals("WINTER") || seasonName.equals("winter")) {
                myseason = Season.WINTER;
            } else if (seasonName.equals("EXIT") || seasonName.equals("exit")) {
                break;
            } else {
                break;
            }
            switch (myseason) {
                case SPRING:
                    System.out.println("Spring:  Flowers bloom and weather is mild");
                    break;
                case SUMMER:
                    System.out.println("SUMMER: Hot and sunny , great for swimming.");
                    break;
                case AUTUMN:
                    System.out.println("AUTUMN: Leaves fall and the air becomes cool.");
                    break;
                case WINTER:
                    System.out.println("WINTER:  Cold and snowy, perfect for hot drinks.");
                    break;
            }

        }
    }
}
