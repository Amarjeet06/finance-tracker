import javafx.geometry.Insets; 
import javafx.geometry.Pos; 
import javafx.scene.Scene; 
import javafx.scene.control.*; 
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox; 
import javafx.stage.Modality; 
import javafx.stage.Stage; 
import java.io.IOException; 
import java.nio.file.Files; 
import java.nio.file.Paths; 
import java.util.ArrayList;
import java.util.List; 

public class TransactionHistory { 

    public TransactionHistory(Stage parentStage) { 

        Stage transactionStage = new Stage(); 
        transactionStage.initModality(Modality.APPLICATION_MODAL); 
        transactionStage.setTitle("Transaction History"); 

        String fileName = "spendings.csv";
        
        // Create TableView
        TableView<String[]> table = new TableView<>();
        
        TableColumn<String[], String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(param -> {
            String[] row = param.getValue();
            return new javafx.beans.property.SimpleStringProperty(row.length > 0 ? row[0] : "");
        });
        dateCol.setPrefWidth(120);
        
        TableColumn<String[], String> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(param -> {
            String[] row = param.getValue();
            return new javafx.beans.property.SimpleStringProperty(row.length > 1 ? "$" + row[1] : "");
        });
        amountCol.setPrefWidth(100);
        
        TableColumn<String[], String> categoryCol = new TableColumn<>("Category");
        categoryCol.setCellValueFactory(param -> {
            String[] row = param.getValue();
            return new javafx.beans.property.SimpleStringProperty(row.length > 2 ? row[2] : "");
        });
        categoryCol.setPrefWidth(150);
        
        TableColumn<String[], String> notesCol = new TableColumn<>("Notes");
        notesCol.setCellValueFactory(param -> {
            String[] row = param.getValue();
            return new javafx.beans.property.SimpleStringProperty(row.length > 3 ? row[3] : "");
        });
        notesCol.setPrefWidth(200);
        
        table.getColumns().addAll(dateCol, amountCol, categoryCol, notesCol);
        
        // Load data
        ArrayList<String[]> transactions = CSVReader.getAllTransactions(fileName);
        for(String[] transaction : transactions) {
            table.getItems().add(transaction);
        }
        
        if(transactions.isEmpty()) {
            table.setPlaceholder(new Label("No transactions found."));
        }
        
        // Export button
        Button exportButton = new Button("Export to Text File");
        exportButton.setOnAction(e -> {
            CSVReader.read(fileName);
            AlertError.showInfo("Export Complete", "Transaction history exported to reports/ExpenseReport.txt");
        });
        
        // Close button
        Button closeButton = new Button("Close");
        closeButton.setOnAction(e -> transactionStage.close());
        
        VBox buttonBox = new VBox(10, exportButton, closeButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10));
        
        BorderPane layout = new BorderPane();
        layout.setCenter(table);
        layout.setBottom(buttonBox);
        
        Scene scene = new Scene(layout, 600, 500); 
        transactionStage.setScene(scene); 
        transactionStage.showAndWait(); 
    } 

}
