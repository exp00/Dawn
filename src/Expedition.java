import java.util.Random;

public class Expedition{
    private int Energy;
    private int MaxEnergy;
    private int row;
    private int column;
    private int posX;
    private int posY;
    private char[][] map;
    private int Collected_Relics;
    private boolean GameActive = false;
    private int Status = 0;

    public int getStatus() {
        return Status;
    }

    public void setStatus(int status) {
        Status = status;
    }

    public void setMaxEnergy(int maxEnergy) {
        MaxEnergy = maxEnergy;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public void setMap(char[][] map) {
        this.map = map;
    }

    public void setCollected_Relics(int collected_Relics) {
        Collected_Relics = collected_Relics;
    }

    public void setEnergy(int energy) {
        Energy = energy;
    }

    public char[][] getMap() {
        return map;
    }

    public int getCollected_Relics() {
        return Collected_Relics;
    }

    public int getColumn() {
        return column;
    }

    public int getEnergy() {
        return Energy;
    }

    public int getMaxEnergy() {
        return MaxEnergy;
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public int getRow() {
        return row;
    }

    public boolean isGameActive() {
        return GameActive;
    }

    public void setGameActive(boolean gameActive) {
        GameActive = gameActive;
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
