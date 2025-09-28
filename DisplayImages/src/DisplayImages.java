import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

public class DisplayImages extends Application {
    public void start(Stage primaryStage){
      GridPane pane = new GridPane();
      pane.setHgap(10);
      pane.setVgap(10);

      Image flag1 = new Image("file:Images/flag1.gif");
      Image flag2 = new Image("file:Images/flag2.gif");
      Image flag6 = new Image("file:Images/flag6.gif");
      Image flag7 = new Image("file:Images/flag7.gif");

      pane.add(new ImageView(flag1), 0, 0);
      pane.add(new ImageView(flag2), 1, 0);
      pane.add(new ImageView(flag6), 0, 1);
      pane.add(new ImageView(flag7), 1, 1);

      Scene scene = new Scene(pane);
      primaryStage.setTitle("Display Images");
      primaryStage.setScene(scene);
      primaryStage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
