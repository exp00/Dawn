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
                System.out.print("1)Left2)Right3)Up4)Down");
                temporary = sc.nextInt();
                exp.Movement(temporary);
                GameActive = exp.Ending();
            }
            System.out.print("Retry? 1)Yes 2)No");
            temporary = sc.nextInt();
            if(temporary == 2){break;}
        }

    }
}
