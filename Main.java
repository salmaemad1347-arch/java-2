//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;
public class Main {
   public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String arr[]= new String[5];
        int[][] gradesArr = new int[5][3];
        for (int n=0 ;n<=4;n++) {
            System.out.println("Enter Your Name");
            arr[n] = input.nextLine();
            for ( int i=0; i <= 2; i++) {
                System.out.println("Enter Your grades");
                int grade = input.nextInt();
                while (grade > 100 || grade < 0) {
                    System.out.println("Invalid grade,try again");
                    grade = input.nextInt();
                }
                gradesArr[n][i] = grade;
                if (grade >= 85)
                    System.out.println("A");
               else if(grade >=75)
                    System.out.println("B");
               else if(grade >= 65)
                    System.out.println("C");
                else if(grade >= 50)
                    System.out.println("D");
                else
                    System.out.println("F");
            }
            input.nextLine();
        }
        /////////////////////////////////////////////////////////////////////////
        int choice ;
        do {
            System.out.println("1. Show All Students names.");
            System.out.println("2. Show all Students grades in each subject.");
            System.out.println("3. Search Student by name.");
            System.out.println("4. Count Passed Students");
            System.out.println("0. Exit");
        System.out.println("Enter number of choice");
            choice=input.nextInt();
            switch (choice) {
                case 1:
                    for (int n=0; n <= 4; n++) {
                        System.out.println(arr[n]);
                    }
                    break;
                case 2:
                    for (int n=0; n <= 4; n++) {
                        System.out.println("student name is " + arr[n]);
                        for (int i= 0; i <= 2; i++) {
                            System.out.println("student's grade is " + gradesArr[n][i]);
                        }
                    }
                    break;
                case 3:
                    input.nextLine();
                    System.out.print("Enter name: ");
                    String search = input.nextLine();
                    boolean found = true;
                    for (int n=0; n < 5; n++) {
                        if (arr[n].equals(search)) {
                            System.out.print("Grades=");
                            for (int i= 0; i <= 2; i++) {
                                System.out.println(gradesArr[n][i] + " ");
                            }
                            System.out.println();
                            found = true;
                            break;
                        }
                    }
                    if (!found)
                        System.out.println("Not found.");
                    break;
                case 4:
                    int count = 0;
                    boolean passedAll = false;
                    for (int n= 0; n <= 4; n++) {
                        for (int i= 0; i <= 2; i++) {
                            if (gradesArr[n][i] >= 50) {
                                passedAll = true;
                            }
                        }}
                    if (passedAll) {
                        count++;
                    }
                    System.out.println("Passed Students =" + count);
                    break;
                case 0:
                    System.out.println("thank you");
                    break;
                default:
                    System.out.println("invalid choice .enter choice from 0 to 4");
                    break ;
            }
        }while (choice!=0) ;

        }
        }

