import java.util.Scanner;

public class Expedition{
    Scanner sc = new Scanner(System.in);
    int Relic1;
    int Relic2;
    int Relic3;
    int Hazard1;
    int Hazard2;
    int Hazard3;
    int Cache;
    int Exit;
    int Energy;
    int MaxEnergy;
    int row;
    int collum;
    int posX;
    int posY;
    int[][] map;
    int Collected_Relics;

    void CurrentMap(){
        System.out.println("===========================");
        System.out.println("Energy:" + MaxEnergy + "/" + Energy + "  Relics: 3/" + Collected_Relics);
        for (int i = 0; i <= row; i++) {
            System.out.print("    ");
            for (int j = 0; j <= collum; j++) {
                System.out.print(" ");
                if (map[posY][posX] == map[i][j]) {System.out.print("@");}
                else if (map[i][j] == 0) {System.out.print("S");}
                else if(map[i][j] == Relic1){System.out.print("R");}
                else if(map[i][j] == Relic2){System.out.print("R");}
                else if(map[i][j] == Relic3){System.out.print("R");}
                else if(map[i][j] == Hazard1){System.out.print("H");}
                else if(map[i][j] == Hazard2){System.out.print("H");}
                else if(map[i][j] == Hazard3){System.out.print("H");}
                else if(map[i][j] == Cache){System.out.print("C");}
                else if(map[i][j] == Exit){System.out.print("X");}
                else {System.out.print(".");}
            }
            System.out.print("\n");
        }
        System.out.println("===========================");
    }

    void Movement(){
        while(true) {
            int a = sc.nextInt();
            if (a == 1) {
                if (posX - 1 >= 0) {posX--;break;}
                else {System.out.println("Invalid Move");}
            }
            else if (a == 2) {
                if (posX + 1 <= collum) {posX++;break;}
                else {System.out.println("Invalid Move");}
            }
            else if (a == 3) {
                if (posY - 1 >= 0) {posY--;break;}
                else {System.out.println("Invalid Move");}
            }
            else if (a == 4) {
                if (posY + 1 <= row) {posY++;break;}
                else {System.out.println("Invalid Move");}
            }
            else {System.out.println("Invalid Command");}
        }
        if(map[posY][posX] == Relic1){Collected_Relics++;Relic1=-2;}
        if(map[posY][posX] == Relic2){Collected_Relics++;Relic2=-2;}
        if(map[posY][posX] == Relic3){Collected_Relics++;Relic3=-2;}
        if(map[posY][posX] == Hazard1){Energy=Energy-2;}
        if(map[posY][posX] == Hazard2){Energy=Energy-2;}
        if(map[posY][posX] == Hazard3){Energy=Energy-2;}
        if(map[posY][posX] == Cache){Energy=Energy+5;Cache=-2;}
        Energy = Energy - 1;
    }

    boolean Ending(){
        if(Energy<=0){
            System.out.println("===========================");
            System.out.println("           DEFEAT");
            System.out.println("       Score = "+Collected_Relics*100);
            System.out.println("===========================");
            return(false);
        }
        if(map[posY][posX]==Exit){
            if(Collected_Relics==3){
                System.out.println("===========================");
                System.out.println("         VICTORY");
                System.out.println("      Score = "+Collected_Relics*100+Energy*5);
                System.out.println("===========================");
                return(false);
            } else {
                System.out.println("===========================");
                System.out.println("         ABANDONED");
                System.out.println("       Score = "+Collected_Relics*100+Energy*5);
                System.out.println("===========================");
                return(false);
            }
        }
        return(true);
    }

    void GetStuff(int Relic1, int Relic2, int Relic3, int Hazard1, int Hazard2, int Hazard3, int Cache, int Exit,int Energy,int row,int collumn){
        this.Relic1=Relic1;
        this.Relic2=Relic2;
        this.Relic3=Relic3;
        this.Hazard1=Hazard1;
        this.Hazard2=Hazard2;
        this.Hazard3=Hazard3;
        this.Cache=Cache;
        this.Exit=Exit;
        this.Energy=Energy;
        MaxEnergy=Energy;
        this.row =row;
        this.collum=collumn;
        this.map = new int[row+1][collumn+1];
        posX = 0;
        posY = 0;
        Collected_Relics = 0;
    }

    void GetMap(int map,int i,int j){
        this.map[i][j] = map;
    }

}
