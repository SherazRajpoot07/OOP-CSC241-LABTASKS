
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // 1. Create components
        Label nameLabel = new Label("Enter Name:");

        TextField nameField = new TextField();

        Button submitButton = new Button("Submit");

        Label resultLabel = new Label();

        // 2. Arrange components
        VBox root = new VBox(10);

        root.getChildren().addAll(
            nameLabel,
            nameField,
            submitButton,
            resultLabel
        );

        // 3. Handle button click
        submitButton.setOnAction(e -> {

            String name = nameField.getText();

            resultLabel.setText("Welcome " + name);

        });

        // 4. Create scene
        Scene scene = new Scene(root, 350, 250);

        // 5. Configure window
        stage.setTitle("My First JavaFX Form");

        stage.setScene(scene);

        stage.show();
    }

    public static void main(String[] args) {

        launch(args);

    }
}
