

public class AddGrade {

    public AddGrade(String ID, int grade, Manager myManager){
        if (grade < 1 || grade > 10){
            throw new IllegalArgumentException("grade must be between 1 and 10");
        }
        myManager.AddGrade(ID, grade);
    }
}