package counter;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.Random;

public class CounterApp2  extends Application {
    static Random number = new Random();
    static int min = -3;
    static int max = 3;
    static  int randomNumber = number.nextInt(min,max);
    static boolean isdisplayed = false;
    public void handleButtons(Button buttonSous, Button buttonAdd, Label labelNumber)
    {
        buttonSous.setOnAction((ActionEvent event) -> {
            if(randomNumber > -3)
            {
                buttonAdd.setDisable(false);
                randomNumber--;
                labelNumber.setText(String.valueOf(randomNumber));
            }else
            {
                buttonSous.setDisable(true);
            }
        });
        buttonAdd.setOnAction((ActionEvent event) -> {
            if(randomNumber < 3)
            {
                buttonSous.setDisable(false);
                randomNumber++;
                labelNumber.setText(String.valueOf(randomNumber));
            }else
            {
                buttonAdd.setDisable(true);
            }
        });
    }
    public HBox getHbox()
    {
        HBox hbox = new HBox(10);
        hbox.setAlignment(Pos.CENTER);
        Button buttonSous = new Button("-");
        Label labelNumber = new Label(String.valueOf(randomNumber));
        labelNumber.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        Button buttonAdd = new Button("+");
        hbox.getChildren().add(buttonSous);
        hbox.getChildren().add(labelNumber);
        hbox.getChildren().add(buttonAdd);
        handleButtons(buttonSous,buttonAdd,labelNumber);

        return hbox;
    }

    public void handleTextField(TextField textField, Label labelWarning)
    {
        labelWarning.setVisible(false);
        labelWarning.setManaged(false);
        textField.setOnKeyReleased( event -> {
            if(textField.getText().trim().length() <3)
            {
                labelWarning.setVisible(true);
                labelWarning.setManaged(true);
            }else
            {
                labelWarning.setVisible(false);
                labelWarning.setManaged(false);
            }
        });

    }

    public VBox getVbox()
    {
        VBox vbox = new VBox(10); // 10 = espacement en pixels entre chaque élément contenu dans vbox.
        vbox.setPadding(new Insets(15)); // Marge intérieure autour de la VBox (entre le bord et l'intérieur de vbox).
        vbox.setStyle("-fx-border-color: black; -fx-border-width: 2px; -fx-border-style: solid;");
        vbox.setAlignment(Pos.CENTER);
        TextField textField = new TextField();
        vbox.getChildren().add(textField);
        Label labelWarning = new Label("Trimmed length must be >=3");
        labelWarning.setTextFill(Color.RED);
        vbox.getChildren().add(labelWarning);
        handleTextField(textField,labelWarning);

        return vbox;
    }
    @Override
    public void start(Stage stage) throws Exception {
        // Structure :  StackPane >VBox>HBox JavaFx


        StackPane root = new StackPane();
        VBox sub_root = getVbox();
        sub_root.getChildren().add(getHbox());
        root.getChildren().add(sub_root);
        // Ajoute une marge intérieur entre les bords du root et son contenu.
        root.setPadding(new Insets(20, 20, 20, 20));
        Scene scene = new Scene(root, 180, 100);
        stage.setTitle("Counter01");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
