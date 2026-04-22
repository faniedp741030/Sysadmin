package za.co.jsf.sysadmin.maingame;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Game extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Button button = new Button("Start Game");

        TextArea textArea = new TextArea();
        textArea.setEditable(false);
        textArea.setWrapText(true);
        textArea.setMaxWidth(Double.MAX_VALUE);
        textArea.setMaxHeight(Double.MAX_VALUE);

        // Fixed: Added '+' signs to connect the strings
        textArea.appendText("\t\tWelcome to 2052\n\n" +
                "AI took over the world as we know it !!!" +
                "\nBig companies went in to battle for AI superiority not researching the impact." +
                "\nLaw enforcement was AI humanoids initially humans made the discions for the" +
                "humanoids. The humans were slowly replaced by AI super systems\n\n" +
                "Doctors and nurses got replaced as these humanoids worked longer hours, one " +
                "humanoid replaced 5 humans");

        // Use a VBox so the button and text area don't stack on top of each other
        VBox root = new VBox(10);
        root.getChildren().addAll(textArea, button);

        Scene scene = new Scene(root, 400, 400);
        stage.setScene(scene);
        stage.setTitle("2052 AI Uprising");
        stage.show();
    }

    // Standard main method to launch JavaFX

}
