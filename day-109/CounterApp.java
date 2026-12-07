package counter;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.util.Random;

import java.util.Random;

public class CounterApp extends Application {


    @Override
    public void start(Stage stage) {

        Random random = new Random();
        int min = -3;
        int max = 3;
        int randomNumber = random.nextInt((max - min) + 1) + min;

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20, 20, 20, 20));
        GridPane sub_root = new GridPane();
        //gap : espace entre les lignes et colonnes
        sub_root.setHgap(10);
        sub_root.setVgap(10);
        //padding : marges intérieures
        sub_root.setPadding(new Insets(20, 20, 20, 20));
        sub_root.setStyle(
                "-fx-border-color: #2c3e50; " +   // Border color
                        "-fx-border-width: 3px; " +       // Border thickness
                        "-fx-border-radius: 8px;"         // Rounded corners
        );

        //add reçoit un noeud, une colonne puis une ligne
        TextField textFieldName = new TextField();
        Button buttonSub = new Button("-");
        Label labelNumber = new Label(String.valueOf(randomNumber));
        Label labelWarning = new Label("trimmed length must be >=3");
        labelWarning.setTextFill(Color.INDIANRED);
        // labelNumber.setVisible(false);
        // labelNumber.setManaged(false);
        Button buttonAdd = new Button("+");
        sub_root.add(textFieldName, 0, 0);
        sub_root.add(buttonSub, 0, 1);
        sub_root.add(labelNumber, 1, 1);
        sub_root.add(buttonAdd, 2, 1);

        handleButtons(buttonSub,buttonAdd,randomNumber,min,max,labelNumber);
        sentenceWarning(textFieldName,labelWarning, sub_root,buttonSub,labelNumber,buttonAdd);
        root.setCenter(sub_root);
        Scene scene = new Scene(root, 180, 100);
        stage.setTitle("Counter00");
        stage.setScene(scene);
        stage.show();


    }

    public void sentenceWarning(TextField textFieldName,Label labelWarning, GridPane sub_root,Button buttonSub,Label labelNumber,Button buttonAdd)
    {

        // textFieldName.setOnKeyPressed(event -> {..} // A une itération de retard.
        textFieldName.setOnKeyTyped(event -> {
            String value = textFieldName.getText();
            if(value.trim().length()< 3){
                sub_root.getChildren().removeAll(labelWarning, buttonSub, labelNumber, buttonAdd);
                sub_root.add(labelWarning,0,1);
                sub_root.add(buttonSub, 0, 2);
                sub_root.add(labelNumber, 1, 2);
                sub_root.add(buttonAdd, 2, 2);
                System.out.println("trimmed length must be >=3");

            }else{
                sub_root.getChildren().removeAll(labelWarning, buttonSub, labelNumber, buttonAdd);
                sub_root.add(buttonSub, 0, 1);
                sub_root.add(labelNumber, 1, 1);
                sub_root.add(buttonAdd, 3, 1);
                System.out.println("c'est bon");
            }
        });

    }
    public void handleButtons(Button buttonSub, Button buttonAdd, int randomNumber, int min, int max,Label labelNumber)
    {
        final Integer[] result = new Integer[1];
        result[0] = randomNumber;
        if (buttonSub != null)
        {
            buttonSub.setOnAction((ActionEvent event) -> {
                if(result[0] > -3 )
                {
                    buttonAdd.setDisable(false);
                    result[0]--;
                    System.out.println(result[0]);
                    labelNumber.setText(String.valueOf(result[0]));

                }else
                {
                    buttonSub.setDisable(true);
                }
            });
        }
        if (buttonAdd != null)
        {
            buttonAdd.setOnAction((ActionEvent event) -> {
                if(result[0] < 3 )
                {
                    buttonSub.setDisable(false);
                    result[0]++;
                    System.out.println(result[0]);
                    labelNumber.setText(String.valueOf(result[0]));

                }else
                {
                    buttonAdd.setDisable(true);
                }
            });
        }
    }
    public static void main(String[] args) {
        launch();
    }
}