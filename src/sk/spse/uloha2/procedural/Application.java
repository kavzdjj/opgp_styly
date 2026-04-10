package sk.spse.uloha2.procedural;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class Application extends javafx.application.Application {

    private int counter = 0;

    @Override
    public void start(Stage stage) {
        Label label = new Label("Počítadlo:");
        label.setStyle(
                "-fx-text-fill: green;" +
                        "-fx-font-family: Serif;"
        );

        TextField textField = new TextField("0");
        textField.setStyle(
                "-fx-text-fill: brown;" +
                        "-fx-font-family: Serif;" +
                        "-fx-border-color: blue;" +
                        "-fx-background-radius: 7px;" +
                        "-fx-border-radius: 7px;"
        );

        Button button = new Button("Plus 1");
        button.setStyle(
                "-fx-text-fill: red;" +
                        "-fx-font-family: Serif;" +
                        "-fx-border-color: green;" +
                        "-fx-background-radius: 7px;" +
                        "-fx-border-radius: 7px;"
        );

        button.setOnAction(e -> {
            counter++;
            textField.setText(String.valueOf(counter));
        });

        HBox root = new HBox(20, label, textField, button);
        root.setPadding(new Insets(10));

        Scene scene = new Scene(root);

        stage.setTitle("Procedural Application 2");
        stage.setScene(scene);
        stage.show();
    }
}