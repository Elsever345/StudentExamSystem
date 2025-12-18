import java.util.ArrayList;

public class Student {

    private Integer id=1;
    private String name;
    private ArrayList<Exam> exams= new ArrayList<>();

    public Student(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Exam> getExams() {
        return exams;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setExams(ArrayList<Exam> exams) {
        this.exams = exams;
    }

    public void addExam(Exam exam){
        this.exams.add(exam);
    }

    public Double calculateAverageScore(){
        if(exams.isEmpty()){
            return 0.0;
        }
        Double score=0.0;
        for(Exam exam:exams){
            score+=exam.getScore();
        }
        return score/exams.size();
    }

    public Boolean hasPassedAllExams(){
        if(!exams.isEmpty()){
            boolean flag=true;
            for(Exam exam:exams){
                if(!exam.isPassed()){
                    flag=false;
                }
            }
            return flag;
        }
        return false;
    }

    public Boolean isPassed(){
        if(calculateAverageScore()>=60 && hasPassedAllExams()){
            return true;
        }
        return false;
    }

    public String passFailStatus(){
        if(isPassed()){
            return "PASS";
        }
        return "FAIL";
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", exams=" + exams +
                ", average score=" + calculateAverageScore() +
                ", PASS / FAIL status=" + passFailStatus() +
                '}';
    }


}
