
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.io.IOException;

public class LescoGUI extends Application {

    private ArrayList<LescoBill> bills = new ArrayList<>();

    @Override
    public void start(Stage stage) {

        Label nameLabel = new Label("Customer Name:");
        TextField nameField = new TextField();

        Label unitsLabel = new Label("Units Consumed:");
        TextField unitsField = new TextField();

        Label rateLabel = new Label("Rate Per Unit:");
        TextField rateField = new TextField();

        Button calculateButton = new Button("Calculate Bill");
        Button saveButton = new Button("Save Bill");
        Button viewButton = new Button("View Records");

        TextArea output = new TextArea();
        output.setEditable(false);

        // Load existing records when application starts
        try {
            bills = BillFileHandler.loadBills();
        }
        catch (IOException | ClassNotFoundException ex) {
            showError("Unable to load existing records.");
        }

        // Calculate bill
        calculateButton.setOnAction(e -> {

            try {

                String name = nameField.getText().trim();

                if (name.isEmpty()) {
                    throw new IllegalArgumentException(
                        "Enter customer name!"
                    );
                }

                int units = Integer.parseInt(
                    unitsField.getText().trim()
                );

                double rate = Double.parseDouble(
                    rateField.getText().trim()
                );

                if (units < 0 || rate < 0) {
                    throw new IllegalArgumentException(
                        "Values cannot be negative!"
                    );
                }

                LescoBill bill =
                    new LescoBill(name, units, rate);

                bills.add(bill);

                output.setText(
                    "Bill Calculated Successfully!\n\n"
                    + bill
                );

            }
            catch (NumberFormatException ex) {

                showError("Enter valid numeric values!");

            }
            catch (IllegalArgumentException ex) {

                showError(ex.getMessage());

            }
        });

        // Save records in binary file
        saveButton.setOnAction(e -> {

            try {

                BillFileHandler.saveBills(bills);

                output.setText(
                    "All bill records saved successfully!"
                );

            }
            catch (IOException ex) {

                showError("Error saving binary file!");

            }
        });

        // Display saved records
        viewButton.setOnAction(e -> {

            try {

                bills = BillFileHandler.loadBills();

                StringBuilder data = new StringBuilder();

                for (LescoBill bill : bills) {

                    data.append(bill.toString());
                    data.append("\n--------------------\n");

                }

                if (bills.isEmpty()) {
                    output.setText("No records found!");
                }
                else {
                    output.setText(data.toString());
                }

            }
            catch (IOException | ClassNotFoundException ex) {

                showError("Error reading binary file!");

            }
        });

        GridPane grid = new GridPane();

        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);

        grid.add(unitsLabel, 0, 1);
        grid.add(unitsField, 1, 1);

        grid.add(rateLabel, 0, 2);
        grid.add(rateField, 1, 2);

        grid.add(calculateButton, 0, 3);
        grid.add(saveButton, 1, 3);
        grid.add(viewButton, 0, 4);

        grid.add(output, 0, 5, 2, 1);

        Scene scene = new Scene(grid, 500, 400);

        stage.setTitle("LESCO Bill Management System");
        stage.setScene(scene);
        stage.show();
    }

    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
