import java.util.ArrayList;
public class Student {
    //-- Fields
    //Made private so that only this class can touch these directly
    private String name;
    private int age;
    private String studentNumber;
    private ArrayList<Double> grades; // ArrayList = a resizable list

    //--Constructor
    //This is where we set parameters for the fields
    public Student(String name, int age, String studentNumber) {
        this.name = name; // "this.name" = the field, "name" = the parameter
        this.age = age;
        this.studentNumber = studentNumber;
        this.grades = new ArrayList<>(); //empty list ready to be filled
    }

    //Methods
    // This is how we get to define what teh fields can do
    public void addGrade(double grade){
        grades.add(grade); // Adding a grade to this student's list
        }
    // Calculate average
    public double getAverage(){
        if(grades.isEmpty())
            return 0.0; //What if no grades yet ? we have to account for that
        double sum = 0;
        for (double grade: grades){ //for each grade in grades
            sum += grade;
        }
        return sum / grades.size();
    }
    //-- Getters and Setters
    public String getName(){return name;}
    public int getAge(){return age;}
    public String getStudentNumber() {return studentNumber;}
    public ArrayList<Double> getGrades() {return grades;}

    public void setName(String name){this.name = name;}
    public void setAge(int age){this.age = age;}
}

