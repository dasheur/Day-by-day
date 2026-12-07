package counter;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import static javafx.application.Application.launch;

public class CounterApp3 extends Application {
    /*
   structure :
       Root StackPane
       SubRoot :
            VBox setAlignement Center :
                Vbox
                ListView<Vbox>
                Vbox :
                    Btn x2
    */
    public ListView<VBox> getListView()
    {
        ListView<VBox> listView= new ListView<>();
        return listView;
    }
    public VBox getSubRoot()
    {
        VBox sub_root = new VBox(10);  // 10 = espacement en pixels entre chaque élément contenu dans vbox.
        
        ListView<VBox> listViewVbox = getListView();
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
