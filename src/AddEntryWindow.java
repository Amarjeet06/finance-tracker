import javafx.geometry.Pos; 

import javafx.scene.Scene; 

import javafx.scene.control.*; 

import javafx.scene.layout.VBox; 

import javafx.stage.Modality; 

import javafx.stage.Stage; 

import java.io.IOException; 

import java.nio.file.Files; 

import java.nio.file.Paths; 

import java.util.List; 

  

public class AddEntryWindow { 

    public AddEntryWindow(Stage parentStage) { 

        Stage addEntryStage = new Stage(); 

        addEntryStage.initModality(Modality.APPLICATION_MODAL); 

        addEntryStage.setTitle("Add Entry"); 

  

        // Date Input 

        DatePicker datePicker = new DatePicker(); 

  

        // Category Selection 

        ComboBox<String> categoryComboBox = new ComboBox<>(); 

        try { 

            List<String> categories = Files.readAllLines(Paths.get("categories.txt")); 

            categoryComboBox.getItems().addAll(categories); 

        } catch (IOException e) { 

            categoryComboBox.getItems().add("Error loading categories"); 

        } 

         

        // Amount Input 

        TextField amountField = new TextField(); 

        amountField.setPromptText("Enter amount"); 

  

        // Additional Note 

        TextArea noteTextArea = new TextArea(); 

        noteTextArea.setPromptText("Enter additional notes..."); 

        noteTextArea.setPrefRowCount(3); 

  

        // Add Button 

        Button addButton = new Button("Add"); 

        addButton.setOnAction(e -> { 
            // Validation
            if(datePicker.getValue() == null) {
                AlertError.showError("Validation Error", "Please select a date.");
                return;
            }
            
            if(categoryComboBox.getValue() == null || categoryComboBox.getValue().isEmpty()) {
                AlertError.showError("Validation Error", "Please select a category.");
                return;
            }
            
            String amountText = amountField.getText().trim();
            if(amountText.isEmpty()) {
                AlertError.showError("Validation Error", "Please enter an amount.");
                return;
            }
            
            double amountValue;
            try {
                amountValue = Double.parseDouble(amountText);
                if(amountValue < 0) {
                    AlertError.showError("Validation Error", "Amount cannot be negative.");
                    return;
                }
            } catch(NumberFormatException ex) {
                AlertError.showError("Validation Error", "Please enter a valid numeric amount.");
                return;
            }

            String selectedDate = datePicker.getValue().toString();
            String selectedCategory = categoryComboBox.getValue();
            String amount = String.valueOf(amountValue);
            String notes = noteTextArea.getText().trim().isEmpty() ? "No Notes" : noteTextArea.getText().trim();
            
            // Sanitize notes and category to prevent CSV injection
            notes = notes.replace(",", ";").replace("\n", " ");
            selectedCategory = selectedCategory.replace(",", ";");
            
            try {
                Writing write = new Writing("spendings.csv");
                write.addData(selectedDate, amount, selectedCategory, notes);
                
                AlertError.showInfo("Success", "Entry added successfully!");
                
                // Check if spending exceeds goal
                double spend = CSVReader.summary("spendings.csv");
                Writing text = new Writing("savingsGoal.txt");
                double goal = text.loadSavingsGoal();
                if(goal > 0 && spend > goal){
                    new AlertError();
                }
                
                // Close window after successful addition
                addEntryStage.close();
            } catch(Exception ex) {
                AlertError.showError("Error", "Failed to save entry: " + ex.getMessage());
            }
        }); 

  

        VBox layout = new VBox(10, new Label("Select Date:"), datePicker, new Label("Select Category:"), categoryComboBox,  

                new Label("Enter Amount:"), amountField, new Label("Additional Notes:"), noteTextArea, addButton); 

        layout.setAlignment(Pos.CENTER); 

         

        Scene scene = new Scene(layout, 300, 350); 

        addEntryStage.setScene(scene); 

        addEntryStage.showAndWait(); 

    } 

}
