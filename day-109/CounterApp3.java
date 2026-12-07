package counter;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import static javafx.application.Application.launch;

public class CounterApp3 extends Application {
    /*
   structure :
       StackPane
       VBox setAlignement Center :
           Vbox
           ListView<Vbox>
           Vbox :
               Btn x2
    */
    @Override
    public void start(Stage stage) throws Exception {
        StackPane root = new StackPane();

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
