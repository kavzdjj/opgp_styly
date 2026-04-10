package sk.spse.uloha3.declarative;

import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class Controller {

    @FXML
    private ImageView obrazok;

    @FXML
    private Slider slider;

    private boolean zvacsene = false;

    @FXML
    private void zatvor() {
        Platform.exit();
    }

    @FXML
    private void rotuj() {
        obrazok.setRotate(slider.getValue());
    }

    @FXML
    private void logoNarovnaj() {
        RotateTransition rotateTransition = new RotateTransition(Duration.millis(250), obrazok);
        rotateTransition.setToAngle(0);
        rotateTransition.play();
    }

    @FXML
    private void logoVrati() {
        RotateTransition rotateTransition = new RotateTransition(Duration.millis(250), obrazok);
        rotateTransition.setToAngle(slider.getValue());
        rotateTransition.play();
    }

    @FXML
    private void logoZvacsi() {
        ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(250), obrazok);

        if (zvacsene) {
            scaleTransition.setToX(1.0);
            scaleTransition.setToY(1.0);
        } else {
            scaleTransition.setToX(1.2);
            scaleTransition.setToY(1.2);
        }

        zvacsene = !zvacsene;
        scaleTransition.play();
    }
}