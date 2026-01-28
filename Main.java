import java.util.Scanner;

public class Main{

    static void menu(){
        System.out.println("Choose A number \n===============");
        System.out.println("1.Add student");
        System.out.println("2.Student info");
        System.out.println("3.Add grade");
        System.out.println("4.Show avg score of student");
        System.out.println("5.Exit");
        System.out.println("Choose A number \n===============");
    }

    public static void main(String[] args){

        Manager myManager = new Manager();

        menu();

    Scanner sc = new Scanner(System.in);

    while(true){
        System.out.println("enter a number between 1 and 5, 6 if you need help:");
        int input = sc.nextInt();
        sc.nextLine();
    // for adding new students
        if (input == 1){
            System.out.println("enter student name and ID:");
            new AddStudent (sc.nextLine(), sc.nextLine(), myManager);

        }
    // for checking the status of students
        else if (input == 2){
            System.out.println("enter student ID:");
            String ID = sc.nextLine();
            myManager.getName(ID);
            myManager.getGrades(ID);
        }
    // for adding new grades to students
        else if (input == 3){
            System.out.println("enter student id and new grade");
            new AddGrade (sc.nextLine(), sc.nextInt(), myManager);
            sc.nextLine();
        }
        // show avg score when user provides ID
        else if (input == 4) {
            System.out.println("enter Student ID to get average:");
            AverageGrade averageGrade = new AverageGrade(sc.nextLine(), myManager);
            System.out.println(averageGrade.calculateAverage());

        }
        // exit the program
        else if (input == 5){
            System.out.println("Exiting program");
            break;
        }
        // help menu
        else if (input == 6){
            menu();
        }
    }

    }


}