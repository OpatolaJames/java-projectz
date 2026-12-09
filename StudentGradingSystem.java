import java.util.Scanner;
public class StudentGradingSystem { 
    public static void main(String[] args) {
        String[] studentNames = {"James Opatola", "John Doe", "Jane Smith", "Alice Johnson", "Bob Brown"}; 
        int[][][] grades = new int [5][2][9];
        for (int i =0; i < grades.length; i++){
            for (int j =0; j < grades[i].length; j++){
                for (int k =0; k < grades[i][j].length; k++){
                    grades[i][j][k] = (int)(Math.random() * 61) + 40; // Generate random grades between 40 and 100
                    System.out.println("Student: " + studentNames[i] + ", Subject: " + (j+1) + ", Grade: " + grades[i][j][k]);
            
                }    
            }    
        } 
                    

    }
}
