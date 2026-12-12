import java.util.Objects;
import java.util.Scanner;

import static javax.swing.text.html.HTML.Attribute.N;

public class Main {
    static Expedition exp = new Expedition();
    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===========================");
        System.out.println("           DAWN");
        System.out.println("        MAIN  MENU");
        System.out.println("1)New Game      2)Exit Game");
        System.out.println("===========================");
        System.out.println("     Turning on capslock"+"\n"+"        recommended");
        System.out.println("    You can always type "+"\n"+"          'HELP'"+"\n"+"       for commands");
        System.out.println("===========================");
        int temporary = sc.nextInt();
        if (temporary == 2) {
            System.out.println("===========================");
            System.out.println("          GOODBYE");
            System.out.println("===========================");
            return;
        }
        System.out.println("===========================");
        System.out.println("    Generating the map");
        exp.gameOn();
    }

    static void CurrentMap(){
        System.out.println("===========================");
        System.out.println("Energy:" + exp.MaxEnergy + "/" + exp.Energy + "  Relics: 3/" + exp.Collected_Relics);
        for (int i = 0; i <= exp.row; i++) {
            System.out.print("    ");
            for (int j = 0; j <= exp.column; j++) {
                System.out.print(" ");
                if (i == exp.posY && j == exp.posX) {System.out.print("@");}
                else{System.out.print(exp.map[i][j]);}
                }
                System.out.print("\n");
            }
        System.out.println("===========================");
    }
    static void Movement() {
        Scanner sc = new Scanner(System.in);
        System.out.println("A)Left D)Right W)Up S)Down");
        System.out.println("===========================");
        while (true) {
            String a = sc.next();
            if (Objects.equals(a, "A")) {
                if (exp.posX - 1 >= 0) {exp.posX--;break;}
                else {System.out.println("Invalid Move");}}
            else if (Objects.equals(a, "D")) {
                if (exp.posX + 1 <= exp.column) {exp.posX++;break;}
                else {System.out.println("Invalid Move");}}
            else if (Objects.equals(a, "W")) {
                if (exp.posY - 1 >= 0) {exp.posY--;break;}
                else {System.out.println("Invalid Move");}}
            else if (Objects.equals(a, "S")) {
                if (exp.posY + 1 <= exp.row) {exp.posY++;break;}
                else {System.out.println("Invalid Move");}}
            else {System.out.println("Invalid Command");}
        }
    }

    static boolean Ending() {
        if (exp.Energy <= 0) {
            System.out.println("===========================");
            System.out.println("           DEFEAT");
            System.out.println("       Score = " + (exp.Collected_Relics * 100));
            System.out.println("===========================");
            exp.GameActive = retry();
            return(false);
        }
        if (exp.map[exp.posY][exp.posX] == 'X') {
            if (exp.Collected_Relics == 3) {
                System.out.println("===========================");
                System.out.println("         VICTORY");
                System.out.println("      Score = " + ((exp.Collected_Relics * 100) + (exp.Energy * 5)));
                System.out.println("===========================");
                exp.GameActive = retry();
                return(false);
            } else {
                System.out.println("===========================");
                System.out.println("         ABANDONED");
                System.out.println("       Score = " + ((exp.Collected_Relics * 100) + (exp.Energy * 5)));
                System.out.println("===========================");
                exp.GameActive = retry();
                return(false);
            }
        }
        return (true);
    }

    static boolean retry(){
        Scanner sc = new Scanner(System.in);
        System.out.println("===========================");
        System.out.println("Retry? 1)Yes 2)No");
        int temporary = sc.nextInt();
        if (temporary == 2) {
            System.out.println("===========================");
            System.out.println("          GOODBYE");
            System.out.println("===========================");
            return(false);
        }
        return(true);
    }
}
