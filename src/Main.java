import java.util.Scanner;

public class Main {
    public static void main(String[] arg) {
        Rando random = new Rando();
        Expedition exp = new Expedition();
        Scanner sc = new Scanner(System.in);
        System.out.println("===========================");
        System.out.println("           DAWN");
        System.out.println("        MAIN  MENU");
        System.out.println("1)New Game      2)Exit Game");
        System.out.println("===========================");
        int temporary = sc.nextInt();
        if (temporary == 2) {
            System.out.println("===========================");
            System.out.println("          GOODBYE");
            System.out.println("===========================");
            return;
        }
        while(true) {
            boolean GameActive = true;
            random.mapGenerate(exp);
            while(GameActive) {
                exp.CurrentMap();
                System.out.println("1)Left 2)Right 3)Up 4)Down");
                exp.Movement();
                System.out.println("===========================");
                GameActive = exp.Ending();
            }
            System.out.println("Retry? 1)Yes 2)No");
            temporary = sc.nextInt();
            if(temporary == 2){
                System.out.println("===========================");
                System.out.println("          GOODBYE");
                System.out.println("===========================");
                break;
            }
        }

    }
}
