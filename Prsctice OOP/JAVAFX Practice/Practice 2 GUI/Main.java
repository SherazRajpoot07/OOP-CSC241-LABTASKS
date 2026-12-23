
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // 1. Create Labels
        Label title = new Label("Student Admission Form");

        Label nameLabel = new Label("Student Name:");

        Label emailLabel = new Label("Email:");

        Label phoneLabel = new Label("Phone:");

        Label passwordLabel = new Label("Password:");

        Label addressLabel = new Label("Address:");

        // 2. Create TextFields
        TextField nameField = new TextField();

        TextField emailField = new TextField();

        TextField phoneField = new TextField();

        // 3. Create PasswordField
        PasswordField passwordField =
            new PasswordField();

        // 4. Create TextArea
        TextArea addressArea = new TextArea();

        addressArea.setPrefRowCount(3);

        // 5. Create Buttons
        Button submitButton = new Button("Submit");

        Button clearButton = new Button("Clear");

        // 6. Create Result Area
        TextArea resultArea = new TextArea();

        resultArea.setEditable(false);

        // 7. Submit Button Event
        submitButton.setOnAction(e -> {

            String name = nameField.getText().trim();

            String email = emailField.getText().trim();

            String phone = phoneField.getText().trim();

            String password = passwordField.getText();

            String address = addressArea.getText().trim();

            // Basic validation
            if (name.isEmpty() ||
                email.isEmpty() ||
                phone.isEmpty() ||
                password.isEmpty() ||
                address.isEmpty()) {

                resultArea.setText(
                    "Please fill all the fields!"
                );

                return;
            }

            // Display submitted information
            resultArea.setText(
                "Admission Information\n\n" +
                "Name: " + name +
                "\nEmail: " + email +
                "\nPhone: " + phone +
                "\nAddress: " + address
            );

        });

        // 8. Clear Button Event
        clearButton.setOnAction(e -> {

            nameField.clear();

            emailField.clear();

            phoneField.clear();

            passwordField.clear();

            addressArea.clear();

            resultArea.clear();

        });

        // 9. Create Layout
        VBox root = new VBox(10);

        root.setPadding(new Insets(20));

        // 10. Add Components
        root.getChildren().addAll(
            title,
            nameLabel,
            nameField,
            emailLabel,
            emailField,
            phoneLabel,
            phoneField,
            passwordLabel,
            passwordField,
            addressLabel,
            addressArea,
            submitButton,
            clearButton,
            resultArea
        );

        // 11. Create Scene
        Scene scene = new Scene(root, 450, 700);

        // 12. Configure Stage
        stage.setTitle("Student Admission Form");

        stage.setScene(scene);

        stage.show();
    }

    public static void main(String[] args) {

        launch(args);

    }
}
