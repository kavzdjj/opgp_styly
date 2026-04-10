package sk.spse.uloha3.declarative;

import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class Controller {

    @FXML
    private ImageView obrazok;

    private boolean zvacsene = false;

    @FXML
    private void zatvor() {
        Platform.exit();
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
        rotateTransition.setToAngle(-12);
        rotateTransition.play();
    }

    @FXML
    private void logoZvacsi() {
        ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(250), obrazok);

        if (zvacsene) {
            scaleTransition.setToX(1.0);
            scaleTransition.setToY(1.0);
        } else {
            scaleTransition.setToX(2.5);
            scaleTransition.setToY(2.5);
        }

        zvacsene = !zvacsene;
        scaleTransition.play();
    }
}