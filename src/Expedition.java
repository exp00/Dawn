import java.util.Random;

public class Expedition{
    int Energy;
    int MaxEnergy;
    int row;
    int column;
    int posX;
    int posY;
    char[][] map;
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
        if(map[posY][posX] == 'R'){Collected_Relics++;map[posY][posX]='.';}
        if(map[posY][posX] == 'H'){Energy=Energy-2;}
        if(map[posY][posX] == 'C'){Energy=Energy+5;map[posY][posX]='.';}
        Energy = Energy - 1;
    }


    void GetStuff(int Energy,int row,int column){
        this.Energy=Energy;
        MaxEnergy=Energy;
        this.row =row;
        this.column=column;
        this.map = new char[row+1][column+1];
        posX = 0;
        posY = 0;
        Collected_Relics = 0;
    }

    void GetMap(char map,int i,int j){this.map[i][j] = map;}

    void mapGenerate(){
        int row = r(12, 5);
        int collum = r(12, 5);
        int Energy = 4 * row * collum;
        char[][] map = new char[row+1][collum+1];
        for (int i = 0; i <= row; i++) {
            for (int j = 0; j <= collum; j++) {
                map[i][j] = '.';
            }
        }

        map[0][0] = 'S';

        int c = 0;
        while(c < 3){
            int a = r(row+1,0);
            int b = r(collum+1,0);
            if (map[a][b] == '.'){
                map[a][b] = 'R';
                c++;
            }
        }

        c = 0;

        while(c < 3){
            int a = r(row+1,0);
            int b = r(collum+1,0);
            if (map[a][b] == '.'){
                map[a][b] = 'H';
                c++;
            }
        }

        while(true){
            int a = r(row+1,0);
            int b = r(collum+1,0);
            if (map[a][b] == '.'){
                map[a][b] = 'X';
                break;
            }
        }

        while(true){
            int a = r(row+1,0);
            int b = r(collum+1,0);
            if (map[a][b] == '.'){
                map[a][b] = 'C';
                break;
            }
        }

        GetStuff(Energy,row,collum);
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
