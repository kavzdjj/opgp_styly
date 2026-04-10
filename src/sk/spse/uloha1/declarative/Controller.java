package sk.spse.uloha1.declarative;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

/**
 * Controller pre FXML súbor – obsahuje logiku aplikácie
 */
public class Controller {

    private int counter = 0;

    @FXML
    private TextField fField;

    @FXML
    private TextField cField;

    @FXML
    private void convertCtoF() {
        try{
            double c = Double.parseDouble(cField.getText());
            double f = (c * 1.8) + 32;
            fField.setText(Double.toString(f));
        } catch (NumberFormatException e){
            Alert alert = new Alert(Alert.AlertType.ERROR);
        }
    }
    @FXML
    private void convertFtoC() {
        try{
            double f = Double.parseDouble(fField.getText());
            double c = f + 1;
            cField.setText(Double.toString(c));
        } catch (NumberFormatException e){
            Alert alert = new Alert(Alert.AlertType.ERROR);
        }
    }
}
