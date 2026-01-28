import java.util.ArrayList;
import java.util.HashMap;

public class AverageGrade{

    private final HashMap<String, ArrayList<Integer>> grades;
    String ID;
    float averageGrade;

    public AverageGrade(String ID, Manager mymanager){
        grades = mymanager.getGradeMap();
        if (!grades.containsKey(ID)) {
            throw new IllegalArgumentException("such student does not exist");
        }
        this.ID = ID;
    }

    public float calculateAverage(){
        ArrayList<Integer> gradeList = grades.get(ID);

        for (int grade : gradeList){
            averageGrade += grade;
        }

            averageGrade /= gradeList.size();
            return averageGrade;

    }

}