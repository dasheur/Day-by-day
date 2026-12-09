package counter;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Random;

import static javafx.application.Application.launch;

public class CounterApp3 extends Application {
    /*
   structure :
       Root StackPane
       SubRoot :
            VBox setAlignement Center :
                Vbox :
                    Label
                ListView<Vbox> :
                    Compteurs
                Hbox :
                    Btn x2
    */
    static int total = 0;
    static ArrayList<Integer> listInt = new ArrayList<>();
    static Random number = new Random();
    static int min = -3;
    static int max = 3;
    static final ArrayList<Integer> arrayRandomNums = new ArrayList<>();
    static int indiceRandom =-1;
    static   Label labelText = new Label("Total = "+ total);
    public void sumTotal()
    {
        if(arrayRandomNums.isEmpty())
        {
            total = 0;
        }else
        {
            total = 0;
            for (int item : arrayRandomNums){
                total +=item;
            }
        }
    }
    public int getRandomNumber()
    {

        return number.nextInt(min,max);
    }
    public void handleButtonsCompteur(Button buttonSous, Button buttonAdd, Label labelNumber,ArrayList<Integer> arrayRandomNums,int indiceRandom)
    {


        buttonSous.setOnAction((ActionEvent event) -> {
            if(arrayRandomNums.get(indiceRandom) > -3)
            {
                buttonAdd.setDisable(false);
                total -=arrayRandomNums.get(indiceRandom);
                arrayRandomNums.set(indiceRandom,arrayRandomNums.get(indiceRandom)-1);
                total +=arrayRandomNums.get(indiceRandom);
                labelNumber.setText(String.valueOf(arrayRandomNums.get(indiceRandom)));
                labelText.setText("Total = "+ total);
            }else
            {
                buttonSous.setDisable(true);
            }
        });
        buttonAdd.setOnAction((ActionEvent event) -> {
            if(arrayRandomNums.get(indiceRandom) < 3)
            {
                buttonSous.setDisable(false);
                total -=arrayRandomNums.get(indiceRandom);
                arrayRandomNums.set(indiceRandom,arrayRandomNums.get(indiceRandom)+1);
                total +=arrayRandomNums.get(indiceRandom);
                labelNumber.setText(String.valueOf(arrayRandomNums.get(indiceRandom)));
                labelText.setText("Total = "+ total);
            }else
            {
                buttonAdd.setDisable(true);
            }
        });
    }

    public HBox getHboxCompteur(ArrayList<Integer> arrayRandomNums,int indiceRandom)
    {
        HBox hbox = new HBox(10);
        hbox.setAlignment(Pos.CENTER);
        Button buttonSous = new Button("-");
        Label labelNumber = new Label(String.valueOf(arrayRandomNums.get(indiceRandom)));
        labelNumber.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        Button buttonAdd = new Button("+");
        hbox.getChildren().add(buttonSous);
        hbox.getChildren().add(labelNumber);
        hbox.getChildren().add(buttonAdd);
        handleButtonsCompteur(buttonSous,buttonAdd,labelNumber,arrayRandomNums,indiceRandom);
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
    public VBox getVboxCompteur()
    {
        arrayRandomNums.add(getRandomNumber());
        indiceRandom++;
        total +=arrayRandomNums.get(indiceRandom);
        labelText.setText("Total = "+ total);
        VBox rootVboxCompteur = new VBox(10); // 10 = espacement en pixels entre chaque élément contenu dans vbox.
        rootVboxCompteur.setPadding(new Insets(15)); // Marge intérieure autour de la VBox (entre le bord et l'intérieur de vbox).
        rootVboxCompteur.setStyle("-fx-border-color: black; -fx-border-width: 1px; -fx-border-style: solid;");
        rootVboxCompteur.setAlignment(Pos.CENTER);
        TextField textField = new TextField();
        String indiceString = String.valueOf(indiceRandom+1);
        textField.setText("Counter #" +indiceString);
        rootVboxCompteur.getChildren().add(textField);
        Label labelWarning = new Label("Trimmed length must be >=3");
        labelWarning.setTextFill(Color.RED);
        rootVboxCompteur.getChildren().add(labelWarning);
        handleTextField(textField,labelWarning);

        rootVboxCompteur.getChildren().add(getHboxCompteur(arrayRandomNums,indiceRandom));
        return  rootVboxCompteur;
    }
    public VBox GetCompteurs()
    {
        VBox rootVboxCompteur = getVboxCompteur();
        return rootVboxCompteur;

    }
    public VBox getFirstVboxForSubRoot()
    {
        VBox firstVbox = new VBox(10);
        firstVbox.setAlignment(Pos.CENTER);
        // Label labelText = new Label("Total = "+ total);
        labelText.setStyle("-fx-font-color: black; -fx-font-style: solid;");
        firstVbox.getChildren().add(labelText);
        return firstVbox;
    }
    public ListView<VBox> getListViewVbox()
    {
        ListView<VBox> listView= new ListView<>();
        return listView;
    }
    public void handleButtonsLastHbox(Button buttonRmvLast,Button buttonAdd,ListView<VBox> listViewVbox)
    {
        buttonRmvLast.setOnAction((ActionEvent event) -> {
            if(!listViewVbox.getItems().isEmpty())
            {
                listViewVbox.getItems().removeLast();
                arrayRandomNums.removeLast();
                indiceRandom -= 1;
                sumTotal();
                labelText.setText("Total = "+ total);
            }
        });
        buttonAdd.setOnAction((ActionEvent event) -> {
            listViewVbox.getItems().add(GetCompteurs());
        });
    }
    public HBox getLastHbox(ListView<VBox> listViewVbox)
    {
        HBox lastHbox = new HBox(7);
        lastHbox.setAlignment(Pos.CENTER);
        Button buttonAdd = new Button("Add");
        lastHbox.getChildren().add(buttonAdd);
        Button buttonRmvLast = new Button("Remove Last");
        lastHbox.getChildren().add(buttonRmvLast);
        handleButtonsLastHbox(buttonRmvLast,buttonAdd,listViewVbox);
        return lastHbox;
    }
    public VBox getSubRoot()
    {
        VBox sub_root = new VBox(10);  // 10 = espacement en pixels entre chaque élément contenu dans vbox.
        sub_root.getChildren().add(getFirstVboxForSubRoot());
        ListView<VBox> listViewVbox = getListViewVbox();
        sub_root.getChildren().add(listViewVbox);
        sub_root.getChildren().add(getLastHbox(listViewVbox));
        return sub_root;
    }

    @Override
    public void start(Stage stage) throws Exception {
        StackPane root = new StackPane();
        root.getChildren().add(getSubRoot());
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
