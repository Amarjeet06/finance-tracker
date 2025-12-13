import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;
import java.util.StringTokenizer;
import java.lang.NumberFormatException;
import java.util.HashMap;

public class CSVReader{
    public static void read(String fileName){
        File file = new File(fileName);
        List<String[]> chart = new ArrayList<>();
        Scanner scanner;
           
        try{
            scanner = new Scanner(file);
            if(scanner.hasNextLine()) {
                scanner.nextLine(); // Skip header
            }
            while(scanner.hasNextLine()){
                String row = scanner.nextLine();
                if(row.trim().isEmpty()) continue;
                // Properly handle CSV parsing - split by comma but handle quoted fields
                String[] value = parseCSVLine(row);
                if(value.length >= 4) {
                    chart.add(value);
                }
            }
            scanner.close();
        }catch(FileNotFoundException e){
            System.out.println("File not found: " + fileName);
            return;
        }

        try{
            // Ensure reports directory exists
            File reportsDir = new File("reports");
            if(!reportsDir.exists()) {
                reportsDir.mkdirs();
            }
            FileWriter writer = new FileWriter("reports/ExpenseReport.txt");
            writer.write("Expense Report\n");
            writer.write("\nDate\t\tAmount\t\tCategory\t\tNotes\n");
            writer.write("------------------------------------------------------------------------\n");
        
            for(String[] line : chart) {
                writer.write(String.format("%-12s\t%-10s\t%-15s\t%s\n", 
                    line[0], line[1], line[2], line.length > 3 ? line[3] : ""));
            }
                
            writer.close();
        }catch(IOException e){
            System.out.println("IO Exception: " + e.getMessage());
        }    
    }
    
    private static String[] parseCSVLine(String line) {
        List<String> fields = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder currentField = new StringBuilder();
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                fields.add(currentField.toString().trim());
                currentField = new StringBuilder();
            } else {
                currentField.append(c);
            }
        }
        fields.add(currentField.toString().trim());
        return fields.toArray(new String[0]);
    }

	public static double summary(String fileName){
		double sum = 0;
		try{
			File file = new File(fileName);
			if(!file.exists()) {
				return 0.0;
			}
			Scanner reader = new Scanner(file);
			if(reader.hasNextLine()) {
				reader.nextLine(); // Skip header
			}
			while(reader.hasNextLine()){
				String line = reader.nextLine().trim();
				if(line.isEmpty()) continue;
				String[] parts = parseCSVLine(line);
				if(parts.length >= 2) {
					try {
						sum += Double.parseDouble(parts[1].trim());
					} catch(NumberFormatException e) {
						// Skip invalid amounts
					}
				}
			}
			reader.close();
		}
		catch(FileNotFoundException e){
			return 0.0;
		}
		catch(Exception e){
			System.out.println("Error reading summary: " + e.getMessage());
			return 0.0;
		}
		return sum;
	}
	
	public static HashMap<String, Double> getCategoryExpenses(String fileName){
		HashMap<String, Double> ans = new HashMap<String, Double>();
		try{
			File file = new File(fileName);
			if(!file.exists()) {
				return ans; // Return empty map instead of null
			}
			Scanner reader = new Scanner(file);
			if(reader.hasNextLine()) {
				reader.nextLine(); // Skip header
			}
			while(reader.hasNextLine()){
				String line = reader.nextLine().trim();
				if(line.isEmpty()) continue;
				String[] parts = parseCSVLine(line);
				if(parts.length >= 3) {
					try {
						String category = parts[2].trim();
						double amount = Double.parseDouble(parts[1].trim());
						ans.put(category, ans.getOrDefault(category, 0.0) + amount);
					} catch(NumberFormatException e) {
						// Skip invalid entries
					}
				}
			}
			reader.close();
		}
		catch(FileNotFoundException e){
			return ans; // Return empty map instead of null
		}
		catch(Exception e){
			System.out.println("Error reading category expenses: " + e.getMessage());
			return ans;
		}
		return ans;
	}
	
	public static ArrayList<String[]> getAllTransactions(String fileName) {
		ArrayList<String[]> transactions = new ArrayList<>();
		try {
			File file = new File(fileName);
			if(!file.exists()) {
				return transactions;
			}
			Scanner reader = new Scanner(file);
			if(reader.hasNextLine()) {
				reader.nextLine(); // Skip header
			}
			while(reader.hasNextLine()) {
				String line = reader.nextLine().trim();
				if(line.isEmpty()) continue;
				String[] parts = parseCSVLine(line);
				if(parts.length >= 3) {
					transactions.add(parts);
				}
			}
			reader.close();
		} catch(Exception e) {
			System.out.println("Error reading transactions: " + e.getMessage());
		}
		return transactions;
	}
    
}
