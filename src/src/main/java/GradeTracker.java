import java.util.ArrayList;

public class GradeTracker {
    //Fields - the data
    private ArrayList<Student> students;

    //Constructor - how to create
    public GradeTracker(){
        this.students = new ArrayList<>(); // Starting with an empty register
    }

    /**
     * Add a student
     *Not hard coding a student's details,
     * however this enables the program to add a student into the empty register
     * @param student
     */
    public void addStudent(Student student){
        students.add(student);
        System.out.println("✅" + student.getName() + " added successfully! ");
    }
    /**
     * Removing a student via their student number
     * There are parameters that can be generated so that they can be unique to the 'schools'
     */
    public void removeStudent(String studentNumber){
        //Looping to check for a match - this is a  classic search pattern
        for (int i = 0; i < students.size(); i ++){
            if(students.get(i).getStudentNumber().equals(studentNumber)) {

            }
        }
    }
}
