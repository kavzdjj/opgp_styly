package sk.spse.uloha4.declarative;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

public class Controller {

    @FXML
    private VBox vbox1;
    @FXML
    private VBox vbox2;
    @FXML
    private VBox vbox3;
    @FXML
    private VBox vbox4;

    @FXML
    private ImageView image1;
    @FXML
    private ImageView image2;
    @FXML
    private ImageView image3;
    @FXML
    private ImageView image4;

    @FXML
    private void randomize() {
        nastavVBox(vbox1, image1);
        nastavVBox(vbox2, image2);
        nastavVBox(vbox3, image3);
        nastavVBox(vbox4, image4);
    }

    private void nastavVBox(VBox vbox, ImageView imageView) {
        vbox.setStyle("-fx-background-color: " + getRandomColor() + ";");
        imageView.setFitWidth(getRandomDouble(80, 170));
        imageView.setFitHeight(getRandomDouble(80, 180));
        imageView.setOpacity(getRandomDouble(0.35, 1.0));
        imageView.setRotate(getRandomDouble(-90, 90));
    }

    private String getRandomColor() {
        int r = (int) (Math.random() * 256);
        int g = (int) (Math.random() * 256);
        int b = (int) (Math.random() * 256);
        return String.format("#%02X%02X%02X", r, g, b);
    }

    private double getRandomDouble(double min, double max) {
        return min + Math.random() * (max - min);
    }

    @FXML
    private void zatvor() {
        Platform.exit();
    }
}