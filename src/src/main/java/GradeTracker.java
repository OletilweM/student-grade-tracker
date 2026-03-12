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
                System.out.println("Student : "+ students.get(i).getName() + " is removed");
                students.remove(i);
                return;//stop once we found and removed them
            }
        }
        System.out.println("Student not found");
    }
    //Find a STUDENT by name
    public Student findStudentByName(String name){
        for(Student student: students){ //"for each student in students"
            if(student.getName().equalsIgnoreCase(name)) {  // case-insensitive match!
                return student;
            }
        }
        return null; //not found - we will handle this safely in Main
    }
    //Display all students
    public void displayAllStudents() {
        if(students.isEmpty()){
            System.out.println("No students registered yet.");
            return;
        }
        System.out.println("\n---Student Register---");
        for(Student student : students){
            System.out.println("👤" + student.getName()
            + " | ID: " + student.getStudentNumber()
            + " | Average: " + student.getAverage());
        }
        System.out.println("------\n");
    }
    //--- Getter

    public ArrayList<Student> getStudents() {
        return students;
    }
}
