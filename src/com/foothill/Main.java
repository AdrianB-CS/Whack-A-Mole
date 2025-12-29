package com.foothill;
/**
Author: Adrian Benjamin
Sets up a 3x3 grid of HolePane objects and also the Start/Stop button controls
 Uses a TimerTask named molePopperObj to randomly pop up moles in a
 timed interval of 500 milliseconds for a period of 500 milliseconds.
 Tracks the current mole position and popsIn the mole when the mouse is pressed, signaling a whack.
 */
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class Main extends Application {
    private static final int UNASSIGNED_MOLE_POSITION = -1; // used to signal resetting of the game
    HolePane[] holePanes = new HolePane[9];
    int currentMolePosition = UNASSIGNED_MOLE_POSITION;
    Timer moleTimer = new Timer(); // used across various button and mouse action handlers

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Button startButton = new Button("Start");
        startButton.setOnAction(actionEvent -> {
            if (moleTimer != null) {
                moleTimer.cancel();
            }

            // this begins the scheduling of randomly appearing moles.
            MolePopper molePopperObj = new MolePopper();
            this.moleTimer = new Timer();
            moleTimer.schedule(molePopperObj, 500, 500);

            // This enhanced for loop ensures that when start is clicked again, it hides the
            // previous position of the popped in mole from the previous round and starts the
            // player with the mole in a fresh randomized spot.
            for (HolePane holePane : holePanes) {
                holePane.hide();
            }
            currentMolePosition = UNASSIGNED_MOLE_POSITION;
        });
        Button stopButton = new Button("Stop");
        stopButton.setOnAction(actionEvent -> {
            if (moleTimer != null) {
                moleTimer.cancel();
            }
        });
        HBox hBox = new HBox(20);
        hBox.getChildren().addAll(startButton, stopButton);

        // This sets the start and stop buttons to align directly in bottom center
        hBox.setAlignment(Pos.BOTTOM_CENTER);

        // creates a mousePressed event handler for all 9 holePanes/cells of the game.
        for (int i = 0; i < holePanes.length; i++) {
           HolePane holePane = new HolePane();
           holePane.setOnMousePressed(mouseEvent -> {
               HolePane clickedHole = (HolePane) mouseEvent.getSource();

               if (clickedHole.whack()) {
                   moleTimer.cancel();
                   currentMolePosition = UNASSIGNED_MOLE_POSITION;
               }
           });
            holePanes[i] = holePane;
        }

        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10, 10, 10, 10));

        int holePanePosition = 0;

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                HolePane holePane = holePanes[holePanePosition];
                gridPane.add(holePane,col,row);
                holePanePosition++;
            }
        }

        // Set up the main BorderPane layout and place the grid in the center
        BorderPane root = new BorderPane();
        root.setBottom(hBox);
        root.setCenter(gridPane);
        BorderPane.setAlignment(hBox, Pos.CENTER);

        Scene scene = new Scene(root,  561, 400);
        stage.setTitle("Whack a Mole");
        stage.setScene(scene);
        stage.show();
    }

    class MolePopper extends TimerTask  {
        // run method hides previous mole, selects a random new position
        // pops the mole out, and sets currentMolePosition to randomPosition
        // in order to remember the last randomly assigned mole position.
        @Override
        public void run() {
            if (currentMolePosition != UNASSIGNED_MOLE_POSITION) {
                HolePane currentHolePane = holePanes[currentMolePosition];
                currentHolePane.hide();
            }
            Random randomGenerator = new Random();

            int randomPosition = randomGenerator.nextInt(9);

            HolePane newRandomPosition = holePanes[randomPosition];

            newRandomPosition.popOut();
            currentMolePosition = randomPosition;
        }
    }
}