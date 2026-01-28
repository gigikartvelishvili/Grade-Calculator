import java.util.ArrayList;
import java.util.HashMap;

public class Manager {
    private final HashMap<String, String> studentDetails = new HashMap<>();
    private final HashMap<String, ArrayList<Integer>> grades = new HashMap<>();

    public HashMap<String, ArrayList<Integer>> getGradeMap(){
        return grades;
    }

    // set new students name and ID from the AddStudent class
    public void setStudent(String ID, String name) {
        if (studentDetails.containsKey(ID)) {
            throw new IllegalArgumentException("there is already a student with this ID");
        }
        studentDetails.put(ID, name);
    }

    // add new grades
    public void AddGrade(String ID, int grade) {
        //check if such student exists in the database
        if (!studentDetails.containsKey(ID)) {
            throw new IllegalArgumentException("no such student");
        }

        //check if ID is already in grades hashmap
        if (!grades.containsKey(ID)) {
            grades.put(ID, new ArrayList<>());
        }
            grades.get(ID).add(grade);

    }

    //to get the name of the student for input = 2
    public void getName(String ID){
        if (!studentDetails.containsKey(ID)){
            throw new IllegalArgumentException("no such student exists");
        }
        System.out.println(studentDetails.get(ID));
    }

    // to show grades for number input = 2
    public void getGrades(String ID){

        if (!studentDetails.containsKey(ID)){
            throw new IllegalArgumentException("no such student exists");
        }

        if (grades.get(ID).isEmpty()){
            System.out.println("student has no grades");
        }
        else{
            System.out.println(grades.get(ID));
        }
    }
}