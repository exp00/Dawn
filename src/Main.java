import java.util.Scanner;

public class Main {
    static Expedition exp = new Expedition();
    public static void main(String[] arg) {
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
        exp.gameOn();
    }

    static void CurrentMap(){
        System.out.println("===========================");
        System.out.println("Energy:" + exp.MaxEnergy + "/" + exp.Energy + "  Relics: 3/" + exp.Collected_Relics);
        for (int i = 0; i <= exp.row; i++) {
            System.out.print("    ");
            for (int j = 0; j <= exp.collum; j++) {
                System.out.print(" ");
                if (exp.map[exp.posY][exp.posX] == exp.map[i][j]) {System.out.print("@");}
                    else if (exp.map[i][j] == 0) {System.out.print("S");}
                    else if(exp.map[i][j] == exp.Relic1){System.out.print("R");}
                    else if(exp.map[i][j] == exp.Relic2){System.out.print("R");}
                    else if(exp.map[i][j] == exp.Relic3){System.out.print("R");}
                    else if(exp.map[i][j] == exp.Hazard1){System.out.print("H");}
                    else if(exp.map[i][j] == exp.Hazard2){System.out.print("H");}
                    else if(exp.map[i][j] == exp.Hazard3){System.out.print("H");}
                    else if(exp.map[i][j] == exp.Cache){System.out.print("C");}
                    else if(exp.map[i][j] == exp.Exit){System.out.print("X");}
                    else {System.out.print(".");}
                }
                System.out.print("\n");
            }
        System.out.println("===========================");
    }
    static void Movement() {
        Scanner sc = new Scanner(System.in);
        System.out.println("1)Left 2)Right 3)Up 4)Down");
        int a = sc.nextInt();
        System.out.println("===========================");
        while (true) {
            if (a == 1) {
                if (exp.posX - 1 >= 0) {exp.posX--;break;}
                else {System.out.println("Invalid Move");}}
            else if (a == 2) {
                if (exp.posX + 1 <= exp.collum) {exp.posX++;break;}
                else {System.out.println("Invalid Move");}}
            else if (a == 3) {
                if (exp.posY - 1 >= 0) {exp.posY--;break;}
                else {System.out.println("Invalid Move");}}
            else if (a == 4) {
                if (exp.posY + 1 <= exp.row) {exp.posY++;break;}
                else {System.out.println("Invalid Move");}}
            else {System.out.println("Invalid Command");}
        }
    }

    static boolean Ending() {
        if (exp.Energy <= 0) {
            System.out.println("===========================");
            System.out.println("           DEFEAT");
            System.out.println("       Score = " + exp.Collected_Relics * 100);
            System.out.println("===========================");
            exp.GameActive = retry();
            return(false);
        }
        if (exp.map[exp.posY][exp.posX] == exp.Exit) {
            if (exp.Collected_Relics == 3) {
                System.out.println("===========================");
                System.out.println("         VICTORY");
                System.out.println("      Score = " + exp.Collected_Relics * 100 + exp.Energy * 5);
                System.out.println("===========================");
                exp.GameActive = retry();
                return(false);
            } else {
                System.out.println("===========================");
                System.out.println("         ABANDONED");
                System.out.println("       Score = " + exp.Collected_Relics * 100 + exp.Energy * 5);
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
