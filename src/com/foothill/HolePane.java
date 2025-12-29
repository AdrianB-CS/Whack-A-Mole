package com.foothill;
/**
Author: Adrian Benjamin
 HolePane extends StackPane holding an ImageView that dynamically presents one of the 3 images.
 These 3 image objects are, empty.png, out.png, and in.png which represent the 3 different positions that the
 mole can be in while the program is running. Each image is dynamically presented based on
 whether popIn, popOut or whack is called. The HolePane represents a fundamental building block of the
 nine cell gridPane of the game, refer to Main class. Defines behaviors for "whack" when the mole is clicked in
 time while popped out "Ouch!!!" appears on screen and mole goes back to popIn.
 */

import javafx.scene.text.Text;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;


public class HolePane extends StackPane {
    Image emptyImage = new Image("com/foothill/empty.png");
    Image outImage = new Image("com/foothill/out.png");
    Image inImage = new Image("com/foothill/in.png");
    ImageView myImageView;
    private Text text;

    public HolePane() {
        myImageView = new ImageView(emptyImage);
        myImageView.setFitWidth(inImage.getWidth());
        myImageView.setFitHeight(inImage.getHeight());
        myImageView.setPreserveRatio(true);
        myImageView.setSmooth(true);
        myImageView.setCache(true);

        text = new Text("");

        this.getChildren().addAll(myImageView, text);
    }


    public void hide() {
        myImageView.setImage(emptyImage);
        text.setText("");
    }

    public void popOut() {
        myImageView.setImage(outImage);
        text.setText("");
    }

    public void popIn() {
        myImageView.setImage(inImage);
        text.setText("Ouch!!!");
    }

    public boolean whack() {
        if (myImageView.getImage() == outImage) {
            text.setText("Ouch!!!");
            popIn();
            return true;
        }
        else {
            return false;
        }
    }
}
