package com.example.caffe;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class Controller {
    @FXML
    private TextArea billArea;

    private double total = 0;
    private int macchiatoCount = 0;

    private void addCoffe(String name ,double price){
        if(name.equals("Macchiato")) {

            macchiatoCount++;

            if(macchiatoCount % 2 == 0) {
                billArea.appendText(name + " - FREE (Offer)\n");
                return;
            }
        }
        billArea.appendText(name+"-$"+price+ "\n");
        total+=price;

    }
    @FXML
    private void addEspresso(){
       addCoffe("Espresso",1.00);
    }
    @FXML
    private void addLatte(){
        addCoffe("Latte",1.5);
    }
    @FXML
    private void addCappuccino(){
        addCoffe("Cappuccino",2);
    }
    @FXML
    private void addAmericano(){
        addCoffe("Americano",3);
    }
    @FXML
    private void addMacchiato(){
        addCoffe("Macchiato",1.2);
    }
    @FXML
    private void addMocha(){
        addCoffe("Mocha",1.5);
    }
    @FXML
    public void clearBill(){
        billArea.clear();
        total=0;
        macchiatoCount=0;

    }
    @FXML
    private void pay(){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Payment");
        alert.setHeaderText("Receipt");
        alert.setContentText("Total amount: $" + String.format("%.2f",total));
        alert.showAndWait();
        billArea.clear();
        total=0;
        macchiatoCount=0;
    }
    @FXML
    private void specailOffer(){
        addMacchiato();
        addMacchiato();
    }

}
