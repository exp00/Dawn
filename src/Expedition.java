import java.util.Random;

public class Expedition{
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
    boolean GameActive = false;

    void gameOn(){
        GameActive = true;
        while(GameActive) {
            mapGenerate();
            while(Main.Ending()) {
                Main.CurrentMap();
                Main.Movement();
                CurrentTile();
            }
        }
    }

    void CurrentTile(){
        if(map[posY][posX] == Relic1){Collected_Relics++;Relic1=-2;}
        if(map[posY][posX] == Relic2){Collected_Relics++;Relic2=-2;}
        if(map[posY][posX] == Relic3){Collected_Relics++;Relic3=-2;}
        if(map[posY][posX] == Hazard1){Energy=Energy-2;}
        if(map[posY][posX] == Hazard2){Energy=Energy-2;}
        if(map[posY][posX] == Hazard3){Energy=Energy-2;}
        if(map[posY][posX] == Cache){Energy=Energy+5;Cache=-2;}
        Energy = Energy - 1;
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

    void mapGenerate(){
        int row = r(12, 5);
        int collum = r(12, 5);
        int Energy = 4 * row * collum;
        int[][] map = new int [row+1][collum+1];
        int temporary = 1;
        for (int i = 0; i <= row; i++) {
            for (int j = 0; j <= collum; j++) {
                map[i][j] = temporary;
                temporary++;
            }
        }

        int Relic1 = r(row*collum,2);
        int Relic2 = r(row*collum,2);
        int Relic3 = r(row*collum,2);
        while(true){
            if(Relic1==Relic2){Relic2 = r(row*collum,2);continue;}
            if(Relic1==Relic3){Relic3 = r(row*collum,2);continue;}
            if(Relic2==Relic3){Relic3 = r(row*collum,2);continue;}
            break;
        }

        int Hazard1 = r(row*collum,2);
        int Hazard2 = r(row*collum,2);
        int Hazard3 = r(row*collum,2);
        while(true){
            if(Hazard1==Hazard2){Hazard2 = r(row*collum,2);continue;}
            if(Hazard1==Hazard3){Hazard3 = r(row*collum,2);continue;}
            if(Hazard2==Hazard3){Hazard3 = r(row*collum,2);continue;}
            if(Hazard1==Relic1){Hazard1 = r(row*collum,2);continue;}
            if(Hazard1==Relic2){Hazard1 = r(row*collum,2);continue;}
            if(Hazard1==Relic3){Hazard1 = r(row*collum,2);continue;}
            if(Hazard2==Relic1){Hazard2 = r(row*collum,2);continue;}
            if(Hazard2==Relic2){Hazard2 = r(row*collum,2);continue;}
            if(Hazard2==Relic3){Hazard2 = r(row*collum,2);continue;}
            if(Hazard3==Relic1){Hazard3 = r(row*collum,2);continue;}
            if(Hazard3==Relic2){Hazard3 = r(row*collum,2);continue;}
            if(Hazard3==Relic3){Hazard3 = r(row*collum,2);continue;}
            break;
        }

        int Exit = r(row*collum,2);
        while(true){
            if(Exit==Hazard1){Exit = r(row*collum,2);continue;}
            if(Exit==Hazard2){Exit = r(row*collum,2);continue;}
            if(Exit==Hazard3){Exit = r(row*collum,2);continue;}
            if(Exit==Relic1){Exit = r(row*collum,2);continue;}
            if(Exit==Relic2){Exit = r(row*collum,2);continue;}
            if(Exit==Relic3){Exit = r(row*collum,2);continue;}
            break;
        }

        int Cache = r(row*collum,2);
        while(true){
            if(Cache==Hazard1){Cache = r(row*collum,2);continue;}
            if(Cache==Hazard2){Cache = r(row*collum,2);continue;}
            if(Cache==Hazard3){Cache = r(row*collum,2);continue;}
            if(Cache==Relic1){Cache = r(row*collum,2);continue;}
            if(Cache==Relic2){Cache = r(row*collum,2);continue;}
            if(Cache==Relic3){Cache = r(row*collum,2);continue;}
            if(Cache==Exit){Cache = r(row*collum,2);continue;}
            break;
        }
        map[0][0] = 0;
        GetStuff(Relic1,Relic2,Relic3,Hazard1,Hazard2,Hazard3,Cache,Exit,Energy,row,collum);
        for(int i=0;i<=row;i++){
            for(int j=0;j<=collum;j++){
                GetMap(map[i][j],i,j);
            }
        }
    }

    int r(int a, int b){
        Random random = new Random();
        while(true) {
            int c = random.nextInt(a);
            if (c >= b) {
                return (c);
            }
        }
    }
}
