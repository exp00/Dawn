import java.io.FileWriter;
import java.util.Formatter;
import java.util.Scanner;
import java.nio.file.Paths;

public class ResultStore {
    public void EnterScore(String name){
        FileWriter fw = null;
        Formatter f = null;
        System.out.println(getWinningScore());
        try {
            fw = new FileWriter("WinningScores.txt",true);
            f = new Formatter(fw);
            f.format("%s,%s\n",name,getWinningScore());
        }

        catch (Exception e) {
            System.out.println("Error while writing scores check if you have a file named 'WinningScores.txt'.");
        }

        finally {if (f != null){f.close();}}
    }

    public void ChangeHighestScore(){
        Scanner read = null;

        try {
            read = new Scanner(Paths.get("WinningScores.txt"));
            while(read.hasNextLine()){
                String[] parts = read.nextLine().trim().split(",");
                if (getHighestScore() <= Integer.parseInt(parts[1].trim())){
                    setHighestScore(Integer.parseInt(parts[1]));
                    setHighestScoreHolder(parts[0]);
                }
            }
        }catch (Exception e){
            System.err.println("Error reading WinningScores.txt: " + e);
            e.printStackTrace();
            System.err.println("Error while writing scores check if the file 'WinningScores.txt' contains anything other than names and scores.");
        }
        finally{if (read != null) read.close();}
    }

    private int WinningScore;
    private int HighestScore = 0;
    private String HighestScoreHolder = "None";


    public void setHighestScoreHolder(String highestScoreHolder) {HighestScoreHolder = highestScoreHolder;}

    public String getHighestScoreHolder() {return HighestScoreHolder;}

    public void setHighestScore(int highestScore) {HighestScore = highestScore;}

    public int getHighestScore() {return HighestScore;}

    public int getWinningScore() {return WinningScore;}

    public void setWinningScore(int winningScore) {WinningScore = winningScore;}
}
