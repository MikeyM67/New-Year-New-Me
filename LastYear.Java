import org.code.theater.*;
import org.code.media.*;


public class LastYear extends Scene {

// Variables
  private String[] images;
  private String[] captions = {
    "Party", 
    "Volleyball tourney",
    "eating seafood boil",
    "friends and I at school",
  };
  
  // Constuctors
  public LastYear() {
    images = FileReader.toStringArray("data2.txt");
  }

  public LastYear(String[] images) {
    this.images = images;
  }

  /**
   * Top level drawScene method
   */
  public void drawScene() {
    drawTitleScreen();
    pause(2.0);
    if (getImageCount() >= 4) {
      drawImagesAndCaptions();
    }

    pause(1.5);
  }

  public void drawTitleScreen() {
    setTitleScreenStyle();
    clear("blue");
    drawText("Pictures", 100, 175);
    drawText("from", 140, 225);
    drawText("Last Year", 100, 275);
  }

  public void drawImagesAndCaptions() {
    setCaptionStyle();
    for (int index = 0; index < images.length; index++) {
      // arguments: image, xPosition, yPosition, width, height, rotation
      drawImage(images[index], 0, 0, 400, 400, 0.0);
      // arguments: text, xPosition, yPosition
      drawText(captions[index], 50, 350);
      // arguments: seconds
      pause(2.0);
    }
  }

  public void setTitleScreenStyle() {
    setTextHeight(50);
    setTextColor("green");
    setTextStyle(Font.SANS, FontStyle.ITALIC);
  }
  
  public void setCaptionStyle() {
    setTextHeight(40);
    setTextColor("white");
    setTextStyle(Font.SERIF, FontStyle.BOLD);
  }


  public int getImageCount() {
    return images.length;
  }
  
}