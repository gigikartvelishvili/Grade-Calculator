

public class AddStudent{


    public AddStudent(String name, String ID, Manager myManager){
        if (name == null || name.length() < 2){
            throw new IllegalArgumentException("The name length is too short");
        }
        if (ID == null || ID.length() != 4){
            throw new IllegalArgumentException("ID should be 4 symbols");
        }
        if (!name.chars().allMatch(Character :: isLetter)){
            throw new IllegalArgumentException("only letters are allowed in name");
        }
        if (!ID.chars().allMatch(Character :: isDigit))
        {
            throw new IllegalArgumentException(("only numbers are allowed in ID"));
        }

        //adding the name and ID to the database
        myManager.setStudent(ID, name);

}

}