import org.code.theater.*;
import org.code.media.*;


public class ThisYear extends Scene {

// Variables
  private String[] newImages;
  private String[] newCaptions = {
    "played with my cousins", 
    "Went on a night hike",
    "took care of my cousin",
    "Got a 4k on Apex",
  
  };
  
  // Constuctors
  public ThisYear() {
    newImages = FileReader.toStringArray("data1.txt");
  }

  public ThisYear(String[] newImages) {
    this.newImages = newImages;
  }

  /**
   * Top level drawScene method
   */
  public void drawNewScene() {
    drawTitleScreen();
    pause(2.0);
    drawImagesAndCaptions();
    drawEndScreen();
  }

  public void drawTitleScreen() {
    setTitleScreenStyle();
    clear("yellow");
    drawText("Pictures", 100, 175);
    drawText("from", 140, 225);
    drawText("This Year", 100, 275);
  }

  public void drawImagesAndCaptions() {
    setCaptionStyle();
    for (int index = 0; index < newImages.length; index++) {
      // arguments: image, xPosition, yPosition, width, height, rotation
      drawImage(newImages[index], 0, 0, 400, 400, 0.0);
      // arguments: text, xPosition, yPosition
      drawText(newCaptions[index], 50, 350);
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
    setTextHeight(30);
    setTextColor("blue");
    setTextStyle(Font.SERIF, FontStyle.BOLD);
  }

  public void setEndScreenStyle() {
    setTextHeight(60);
    setTextColor("white");
    setTextStyle(Font.MONO, FontStyle.BOLD_ITALIC);
  }

  public void drawEndScreen() {
    setTextHeight(60);
    setTextColor("white");
    setTextStyle(Font.MONO, FontStyle.BOLD_ITALIC);
  }
  
}