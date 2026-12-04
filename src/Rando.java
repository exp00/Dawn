import java.util.Random;

public class Rando {
    void mapGenerate(Expedition exp){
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
        exp.GetStuff(Relic1,Relic2,Relic3,Hazard1,Hazard2,Hazard3,Cache,Exit,Energy,row,collum);
        for(int i=0;i<=row;i++){
            for(int j=0;j<=collum;j++){
                exp.GetMap(map[i][j],i,j);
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
