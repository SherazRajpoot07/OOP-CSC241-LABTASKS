import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.HPos;
import javafx.geometry.Pos;

public class ElectricityBillApp extends Application{

@Override
public void start(Stage stage){

GridPane page1=new GridPane();
page1.setPadding(new Insets(20));
page1.setHgap(10);
page1.setVgap(15);
Label title=new Label("Electricity Bill Management");
title.setAlignment(Pos.CENTER);
title.setAlignment(Pos.CENTER);
Label nameLabel=new Label("Customer Name");
Label idLabel=new Label("Cusomer ID");
Label meterLabel=new Label("Meter Number");
Label connectionLabel=new Label("Connection Type");
TextField nameField=new TextField();
nameField.setPromptText("Enter customer name");
TextField idField=new TextField();
idField.setPromptText("Enter customer ID");
TextField meterField=new TextField();
meterField.setPromptText("Enter meter number");
ComboBox<String> roleBox = new ComboBox<>();
roleBox.getItems().addAll("Domestic","Commercial");
roleBox.setPromptText("Select a type");
String selected = roleBox.getValue();
if (selected != null) {
    System.out.println("User picked: " + selected);
}

Label validation1=new Label();
Button nextButton=new Button("Next");

page1.add(nameLabel,0,0);
page1.add(nameField,0,1);
page1.add(idLabel,0,2);
page1.add(idField,0,3);
page1.add(meterLabel,0,4);
page1.add(meterField,0,5);
page1.add(connectionLabel,0,6);
page1.add(roleBox,0,7);
page1.add(validation1,0,8,3,1);
page1.add(nextButton,2,9);

VBox root1=new VBox(20);
root1.getChildren().addAll(
title,
page1


);

Scene scene1=new Scene(root1,400,500);

GridPane details=new GridPane(); 
 Label title1=new Label("Electricity Bill Calculator"); 
 Label heading=new Label("CUSTOMER DETAILS");
 Label customerInfo=new Label();
 Label idInfo=new Label();
 
details.setPadding(new Insets(20));
details.setHgap(10);
details.setVgap(15);

details.add(title1,0,0,3,1);
GridPane.setHalignment(title1,HPos.CENTER);
details.add(heading,0,1);
details.add(customerInfo,0,2);
details.add(idInfo,0,3);


Label meterTitle=new Label("Meter Reading");
Label previousReading=new Label("Previous Reading");
TextField previousField=new TextField();
Label currentReading=new Label("Current Reading");
TextField currentField=new TextField();
VBox meterDetails=new VBox(10);
meterDetails.getChildren().addAll(
  meterTitle,
  previousReading,
  previousField,
  currentReading,
  currentField
);

Label summaryTitle=new Label("Bill Summary");
Label unitLabel=new Label("Units");
Label chargesLabel=new Label("Charges");
Label taxLabel=new Label("Tax");
Label fixedLabel=new Label("Fixed");
Label totalLabel=new Label("Total:Rs.");

VBox summaryDetails=new VBox(10);
 summaryDetails.getChildren().addAll(
  summaryTitle,
  unitLabel,
  chargesLabel,
  taxLabel,
  fixedLabel,
  totalLabel
   
);
HBox mainLayout=new HBox(50);
mainLayout.getChildren().addAll(
 meterDetails,
 summaryDetails
  

);

Label validation2=new Label();
Button calculateButton=new Button("Calculate Bill");
Button backButton=new Button("Back");
Button clearButton=new Button("Clear");
Button exitButton=new Button("Exit");
HBox buttons=new HBox(10);
buttons.getChildren().addAll(
 calculateButton,
 backButton,
 clearButton,
 exitButton
);

VBox calculator=new VBox(10);
calculator.getChildren().addAll(
   details,
   mainLayout,
   validation2,
   buttons
   



);







Scene scene2=new Scene(calculator,450,500);

nextButton.setOnAction(e->{
 String name =nameField.getText().trim();
 String id=idField.getText().trim();
 String meter=meterField.getText().trim();
 
 if(name.isEmpty()||id.isEmpty()||meter.isEmpty()){
    validation1.setText("Validation Error! Enter the require fields");
    return;

    
  }
else{
      validation1.setText("Validation Done");
      customerInfo.setText("Customer:"+name);
      idInfo.setText("Customer Id:"+id);


}
stage.setScene(scene2);
   
});
calculateButton.setOnAction(e->{
String preReading=previousField.getText();
String currReading=currentField.getText();

unitLabel.setText("Units");
chargesLabel.setText("Charges");
taxLabel.setText("Tax");
fixedLabel.setText("Fixed");
totalLabel.setText("Total:Rs.");


 double previous;
try{
previous=Double.parseDouble(preReading);

 if(!Double.isFinite(previous)||previous<0){
 validation2.setText("Error reading must be finite and greter than zero");
 return;

}
}
 catch (NumberFormatException ex) {
      validation2.setText( "Error: Enter a positive whole number of days.");
              return;
            }
double current;
try{
 current=Double.parseDouble(currReading);

 if(!Double.isFinite(current)||current<0||current<previous){
 validation1.setText("Error reading must be finite and greter than previous reading");
 return;

}
 }
catch (NumberFormatException ex) {
      validation2.setText( "Error: Enter a positive whole number of days.");
              return;
            }

BillCalculator bill=new BillCalculator(previous,current);
double units=bill.calculteUnits();
double charges=bill.calculateElectricityCharges();
double tax=bill.calculateTax();
int fix=500;
double total=bill. calculateTotalBills();

unitLabel.setText("Units"+units);
chargesLabel.setText("Charges"+charges);
taxLabel.setText("Tax"+tax);
fixedLabel.setText("Fixed"+fix);
totalLabel.setText("Total:Rs."+total);
validation1.setText("Bill Calculated");



});
backButton.setOnAction(e->{
  stage.setScene(scene1);


});

exitButton.setOnAction(e->{
  stage.close();

});
clearButton.setOnAction(e->{
 previousField.clear();
 currentField.clear();

unitLabel.setText("Units");
chargesLabel.setText("Charges");
taxLabel.setText("Tax");
fixedLabel.setText("Fixed");
totalLabel.setText("Total:Rs.");




});









stage.setTitle("Electricity Bill Management System");
stage.setScene(scene1);
stage.show();






}
public static void main(String args[]){
 launch(args);

}





}