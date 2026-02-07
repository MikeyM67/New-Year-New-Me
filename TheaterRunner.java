import org.code.theater.*;

public class TheaterRunner {
  public static void main(String[] args) {

    LastYear lastYear = new LastYear();

    lastYear.drawScene();

    ThisYear thisYear = new ThisYear();

    thisYear.drawNewScene();

    Theater.playScenes(thisYear, lastYear);


    
    
  }
}