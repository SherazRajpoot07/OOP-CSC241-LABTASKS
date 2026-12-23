import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.stage.Stage;

public class Main extends Application {
@Override
public void start(Stage stage){
//Labels:
Label title = new Label("Student Admission Form");
Label nameLabel=new Label("Name");
Label regLabel=new Label("Registration Number");
Label emailLabel=new Label("Email");
Label phoneLabel=new Label("Phone");
Label passLabel=new Label("Password");
Label addressLabel=new Label("Address");

//Textfields
TextField nameField=new TextField();
TextField regField=new TextField();
TextField emailField=new TextField();
TextField phoneField=new TextField();

//PasswordField

PasswordField passField=new PasswordField();

//TextArea

TextArea addressArea=new TextArea();
addressArea.setPrefRowCount(3);
TextArea resultArea=new TextArea();
resultArea.setEditable(false);

Button submitButton=new Button("Submit");
Button cancelButton=new Button("Cancel");

submitButton.setOnAction(e ->{
    String name=nameField.getText().trim();
    String regis=regField.getText().trim();
    String email=emailField.getText().trim();
    String phone=phoneField.getText();
    String address=addressArea.getText();
if(name.isEmpty()||regis.isEmpty()
||email.isEmpty()||phone.isEmpty()
||address.isEmpty()
){resultArea.setText("Fill all the fields");
return;
   
}

 resultArea.setText(
                "Admission Information\n\n" +
                "Name: " + name +
                "\nRegistration"+regis+
                "\nEmail: " + email +
                "\nPhone: " + phone +
                "\nAddress: " + address
            );


});
cancelButton.setOnAction(e ->{
           nameField.clear();

            emailField.clear();

            phoneField.clear();

            passField.clear();

            addressArea.clear();

            resultArea.clear();

});

VBox root=new VBox(10);
root.setPadding(new Insets(20));

 root.getChildren().addAll(
            title,
            nameLabel,
            nameField,
            regLabel,
	    regField,
            emailLabel,
            emailField,
            phoneLabel,
            phoneField,
            passLabel,
            passField,
            addressLabel,
            addressArea,
            submitButton,
            cancelButton,
            resultArea
        );

 Scene scene = new Scene(root, 450, 700);

        // 12. Configure Stage
        stage.setTitle("Student Admisson Form");

        stage.setScene(scene);

        stage.show();
    }

    public static void main(String[] args) {

        launch(args);

    }





}

