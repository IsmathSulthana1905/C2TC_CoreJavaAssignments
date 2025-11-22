package com.tnsif.assignment6;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentTestScoreTracker {
	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);

     // Read array size
     int n = sc.nextInt();

     // Read array elements
     int[] scores = new int[n];
     for (int i = 0; i < n; i++) {
         scores[i] = sc.nextInt();
     }

     // Convert array to ArrayList
     ArrayList<Integer> scoreList = new ArrayList<>();
     for (int s : scores) {
         scoreList.add(s);
     }

     // Output
     System.out.println("Elements in the ArrayList:");
     for (Integer s : scoreList) {
         System.out.println(s);
     }

     sc.close();
 }

}
