import java.io.*;
import java.util.*;

public class Writing{
	private String fileName;
	
	public Writing(String fileNameIn){
		fileName = fileNameIn;
	}
	
	public double loadSavingsGoal(){
		double goal = 0;
		try{
			File file = new File(fileName);
			if(!file.exists()) {
				return 0;
			}
			Scanner reader = new Scanner(file);
			if(reader.hasNextLine()) {
				reader.nextLine();//get rid of header
			}
			while(reader.hasNext()){
				try {
					goal = reader.nextDouble();
					if(reader.hasNextLine()) {
						reader.nextLine();
					}
				} catch(InputMismatchException e) {
					if(reader.hasNextLine()) {
						reader.nextLine();
					}
				}
			}
			reader.close();
		}
		catch(FileNotFoundException e){
			return 0;
		}
		catch(Exception e){
			return 0;
		}
		return goal;
	}
	
	public void saveSavingsGoal(double goal){
		try{
			FileWriter file;
			file = new FileWriter(fileName);
			file.append("Saving goal:\n" + goal + "\n");
			file.close();
		}
		catch(IOException e){
			System.out.println(e);
		}
	}
		
	
	public void addData(String dateIn, String amountIn, String categoryIn, String notesIn){
		boolean exists = true; 
		try{
			File file = new File(fileName);
			int rows = 0;
			Scanner reader = new Scanner(file);
			while(reader.hasNextLine()){
				reader.nextLine();
				rows++;
			}
			reader.close();
		}
		catch(FileNotFoundException e){
			exists = false;
		}
		try{
			FileWriter file;
			file = new FileWriter(fileName, true);
			if(!exists){
				file.append("Date, Amount, Category, Notes\n");
			}
		
			file.append(dateIn + ",");
			file.append(amountIn + ",");
			file.append(categoryIn + ",");
			file.append(notesIn + ",\n");
			
			file.close();
		}
		catch(IOException e){
			System.out.println(e);
		}	
	}
	public void addCategory(String catIn){
		try{
			FileWriter file;
			file = new FileWriter(fileName, true);
		
			file.append(catIn + "\n");
			file.close();
		}
		catch(IOException e){
			System.out.println(e);
		}
		
		
	}
}
