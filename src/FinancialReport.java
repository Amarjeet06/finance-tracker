import javafx.geometry.Insets;
import javafx.geometry.Pos; 
import javafx.scene.Scene; 
import javafx.scene.control.*; 
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox; 
import javafx.stage.Modality; 
import javafx.stage.Stage; 
import javafx.scene.chart.PieChart; 
import java.util.Map; 

public class FinancialReport { 

    public FinancialReport(Stage parentStage) { 

        Stage financialStage = new Stage(); 
        financialStage.initModality(Modality.APPLICATION_MODAL); 
        financialStage.setTitle("Financial Report"); 
        
        Writing write = new Writing("savingsGoal.txt");
        double sum = CSVReader.summary("spendings.csv");
        double goal = write.loadSavingsGoal();
        
        // Create pie chart
        PieChart pieChart = new PieChart();
        pieChart.setTitle("Expenses by Category");
        Map<String, Double> expenses = CSVReader.getCategoryExpenses("spendings.csv");
        
        if(expenses != null && !expenses.isEmpty()) {
            for (Map.Entry<String, Double> entry : expenses.entrySet()) {
                if(entry.getValue() > 0) {
                    pieChart.getData().add(new PieChart.Data(entry.getKey() + " ($" + String.format("%.2f", entry.getValue()) + ")", entry.getValue()));
                }
            }
        } else {
            Label noDataLabel = new Label("No expense data available.");
            pieChart.setTitle("No Data");
        }
        
        pieChart.setPrefSize(500, 400);
        
        // Financial summary
        VBox summaryBox = new VBox(15);
        summaryBox.setAlignment(Pos.CENTER_LEFT);
        summaryBox.setPadding(new Insets(20));
        
        Label titleLabel = new Label("Financial Summary");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        Label goalLabel = new Label("Monthly Savings Goal: ");
        Label goalValue = new Label("$" + String.format("%.2f", goal > 0 ? goal : 0.0));
        goalValue.setStyle("-fx-font-weight: bold;");
        
        Label spendingLabel = new Label("Total Spending: ");
        Label spendingValue = new Label("$" + String.format("%.2f", sum));
        spendingValue.setStyle("-fx-font-weight: bold;");
        
        Label remainingLabel = new Label("Remaining: ");
        double remaining = (goal > 0 ? goal : 0) - sum;
        Label remainingValue = new Label("$" + String.format("%.2f", remaining));
        if(remaining < 0) {
            remainingValue.setStyle("-fx-font-weight: bold; -fx-text-fill: red;");
        } else {
            remainingValue.setStyle("-fx-font-weight: bold; -fx-text-fill: green;");
        }
        
        HBox goalBox = new HBox(10, goalLabel, goalValue);
        HBox spendingBox = new HBox(10, spendingLabel, spendingValue);
        HBox remainingBox = new HBox(10, remainingLabel, remainingValue);
        
        summaryBox.getChildren().addAll(titleLabel, goalBox, spendingBox, remainingBox);
        
        // Refresh button
        Button refreshButton = new Button("Refresh");
        refreshButton.setOnAction(e -> {
            financialStage.close();
            new FinancialReport(parentStage); // Reload with fresh data
        });
        
        Button closeButton = new Button("Close");
        closeButton.setOnAction(e -> financialStage.close());
        
        HBox buttonBox = new HBox(10, refreshButton, closeButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10));
        
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(pieChart, summaryBox, buttonBox);

        Scene scene = new Scene(layout, 700, 700); 
        financialStage.setScene(scene); 
        financialStage.showAndWait(); 
    } 

}
