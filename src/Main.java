import java.util.Scanner;

public class Main {
    static Expedition exp = new Expedition();
    static ResultStore rs = new ResultStore();
    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===========================");
        System.out.println("           DAWN");
        System.out.println("        MAIN  MENU");
        System.out.println("1)New Game      2)Exit Game");
        System.out.println("===========================");
        System.out.println("    You can always type "+"\n"+"          'help'"+"\n"+"       for commands");
        System.out.println("===========================");
        while (true) {
            String temporary = sc.next();
            if (temporary.equalsIgnoreCase("2")) {
                System.out.println("===========================");
                System.out.println("          GOODBYE");
                System.out.println("===========================");
                return;
            } else if (temporary.equalsIgnoreCase("1")){break;}
            Command(temporary);
        }
        System.out.println("===========================");
        System.out.println("    Generating the map");

        exp.setGameActive(true);
        while(exp.isGameActive()){
            exp.mapGenerate();
            while(Ending()) {
                CurrentMap();
                Movement_Command();
                exp.CurrentTile();
            }
        }
    }

    static void CurrentMap(){
        System.out.println("===========================");
        System.out.println("Energy:" + exp.getMaxEnergy() + "/" + exp.getEnergy() + "  Relics: 3/" + exp.getCollected_Relics());
        for (int i = 0; i <= exp.getRow(); i++) {
            System.out.print("    ");
            for (int j = 0; j <= exp.getColumn(); j++) {
                System.out.print(" ");
                if (i == exp.getPosY() && j == exp.getPosX()) {System.out.print("@");}
                else{System.out.print(exp.getMap()[i][j]);}
                }
                System.out.print("\n");
            }
        System.out.println("===========================");
    }

    static void Movement_Command() {
        Scanner sc = new Scanner(System.in);
        System.out.println("L)Left R)Right U)Up D)Down");
        System.out.println("===========================");
        while (true) {
            String a = sc.next().trim();
            if (a.equalsIgnoreCase("L")) {
                if (exp.getPosX() - 1 >= 0) {exp.setPosX(exp.getPosX()-1);break;}
                else {System.out.println("Invalid Move");}}
            else if (a.equalsIgnoreCase("R")) {
                if (exp.getPosX() + 1 <= exp.getColumn()) {exp.setPosX(exp.getPosX()+1);break;}
                else {System.out.println("Invalid Move");}}
            else if (a.equalsIgnoreCase("U")) {
                if (exp.getPosY() - 1 >= 0) {exp.setPosY(exp.getPosY()-1);break;}
                else {System.out.println("Invalid Move");}}
            else if (a.equalsIgnoreCase("D")) {
                if (exp.getPosY() + 1 <= exp.getRow()) {exp.setPosY(exp.getPosY()+1);break;}
                else {System.out.println("Invalid Move");}}
            Command(a);
        }
    }

    static void Command(String a){
        Scanner sc = new Scanner(System.in);
        while(true) {
            if (a.equalsIgnoreCase("help")) {
                System.out.println("U D L R status map help quit");
            } else if (a.equalsIgnoreCase("status")) {
                if (exp.isGameActive()) {
                    System.out.println("ACTIVE");
                } else {
                    if (exp.getStatus() == 0){System.out.println("NOT_STARTED");}
                    else if (exp.getStatus() == 1){System.out.println("VICTORY");}
                    else if (exp.getStatus() == 2){System.out.println("DEFEAT");}
                    else if (exp.getStatus() == 3){System.out.println("ABANDONED");}
                }
            } else if (a.equalsIgnoreCase("map")) {
                if (exp.isGameActive()){System.out.println("===========================");
                    for (int i = 0; i <= exp.getRow(); i++) {
                        System.out.print("    ");
                        for (int j = 0; j <= exp.getColumn(); j++) {
                            System.out.print(" ");
                            {System.out.print(exp.getMap()[i][j]);}
                        }
                        System.out.print("\n");
                    }
                    System.out.println("===========================");
                } else {
                    System.out.println("No Map");
                }
            } else if (a.equalsIgnoreCase("quit")) {
                System.out.println("===========================");
                System.out.println("          GOODBYE");
                System.out.println("===========================");
                System.exit(0);
            } else {System.out.println("Invalid Command");}
            break;
        }
    }

    static boolean Ending() {
        if (exp.getEnergy() <= 0) {
            System.out.println("===========================");
            System.out.println("           DEFEAT");
            System.out.println("       Score = " + (exp.getCollected_Relics() * 100));
            System.out.println("===========================");
            exp.setStatus(2);
            exp.setGameActive(false);
            exp.setGameActive(retry());
            return(false);
        }
        if (exp.getMap()[exp.getPosY()][exp.getPosX()] == 'X') {
            if (exp.getCollected_Relics() == 3) {
                Scanner sc = new Scanner(System.in);
                rs.setWinningScore((exp.getCollected_Relics() * 100) + (exp.getEnergy() * 5));
                System.out.println(rs.getWinningScore());
                System.out.println("Do you want to save your current score?");
                System.out.println("Y)Yes N)No");
                String a = sc.next();
                if (a.equalsIgnoreCase("Y")){
                    System.out.print("Your name : ");
                    a = sc.next();
                    rs.EnterScore(a);
                }
                rs.ChangeHighestScore();
                System.out.println("===========================");
                System.out.println("         VICTORY");
                System.out.println("      Score = " + rs.getWinningScore());
                System.out.println("Highest Score Holder = "+ rs.getHighestScoreHolder());
                System.out.println("    Highest Score = "+ rs.getHighestScore());
                System.out.println("===========================");
                exp.setStatus(1);
                exp.setGameActive(false);
                exp.setGameActive(retry());
                return(false);
            } else {
                System.out.println("===========================");
                System.out.println("         ABANDONED");
                System.out.println("       Score = " + ((exp.getCollected_Relics() * 100) + (exp.getEnergy() * 5)));
                System.out.println("===========================");
                exp.setStatus(3);
                exp.setGameActive(false);
                exp.setGameActive(retry());
                return(false);
            }
        }
        return (true);
    }

    static boolean retry(){
        Scanner sc = new Scanner(System.in);
        System.out.println("===========================");
        System.out.println("Retry? Y)Yes N)No");
        String temporary = sc.next();
        while(true) {
            if (temporary.equalsIgnoreCase("N")) {
                System.out.println("===========================");
                System.out.println("          GOODBYE");
                System.out.println("===========================");
                return (false);
            } else if (temporary.equalsIgnoreCase("Y")){break;}
            Command(temporary);
            temporary = sc.next().trim();
        }
        return(true);
    }
}
