import java.util.ArrayList;

public class StudentService {

    ArrayList<Student> students = new ArrayList<>();
    int nextId=1;

    public void addStudent(String name) {
        students.add(new Student(nextId++,name));
    }

    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public Student findTopStudent(){
        if(students.isEmpty()){
            return null;
        }
        Student topStudent=students.get(0);
        Double maxScore=topStudent.calculateAverageScore();
        for(Student student : students){
            Double studentScore=student.calculateAverageScore();
            if(studentScore>maxScore){
                maxScore=studentScore;
                topStudent=student;
            }
        }
        return topStudent;
    }

    public void printStudentsWithStatus(){
        for(Student student : students){
            String name= student.getName();
            String status= student.passFailStatus();
            System.out.println(name+" - " + status);
        }
    }

}
