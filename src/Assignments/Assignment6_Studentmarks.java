package Assignments;

public class Assignment6_Studentmarks {
    public static void main(String[] args) {

        // Creating arrays for Student names and marks
        String[] studentnames = {"Suresh", "Mahesh", "Naresh"};
        int[] studentmarks = {75, 80, 82};

        // Creating another array to store updated marks
        int[] updatedMarks = new int[studentmarks.length];

        int total = 0; // for average calculation

        //Using for loop to add 10 marks using assignment operator
        
        for (int i = 0; i < studentmarks.length; i++) {
        	//here copying original old marks
            updatedMarks[i] = studentmarks[i]; 
            
            //now adding 10 to the old marks with operator +=
            updatedMarks[i] += 10;  
            
            //crating total marks to calculate average
            total += updatedMarks[i];
        }

        // Calculating average by using below
        double average = (double) total / studentmarks.length;

        // Printing the final results
        System.out.println("---- Updated Marks ----");
        
        //here using for loop to print all students updated marks with there names
        for (int i = 0; i < studentnames.length; i++) {
            System.out.println(studentnames[i] + " : " + updatedMarks[i]);
        }

        System.out.println("Average Marks after adding 10: " + average);
    }
}
