import java.util.ArrayList;

public class StudentManagementSystem {

    ArrayList<Student> studentList = new ArrayList<>();

    Student stu1 = new Student("Khulz",111);
    Student stu2 = new Student("Mhele",222);
    Student stu3 = new Student("Sakes",333);
    Student stu4 = new Student("Phish",444);
    Student stu5 = new Student("Ndora",555);

    public StudentManagementSystem() {


        stu1.addMark(88);
        stu1.addMark(90);
        stu1.addMark(83);

        stu2.addMark(80);
        stu2.addMark(86);
        stu2.addMark(78);

        stu3.addMark(88);
        stu3.addMark(85);
        stu3.addMark(79);

        stu4.addMark(90);
        stu4.addMark(69);
        stu4.addMark(70);

        stu5.addMark(81);
        stu5.addMark(67);
        stu5.addMark(77);

        studentList.add(stu1);
        studentList.add(stu2);
        studentList.add(stu3);
        studentList.add(stu4);
        studentList.add(stu5);

    }
    public void displayAllStudents(){

        for(int x = 0; x < studentList.size();x++){


            System.out.println(studentList.get(x));

        }
    }
    public Student searchStudent(int studentNumber){

        for(int x = 0; x < studentList.size();x++){

            if(studentNumber == studentList.get(x).getStudentNumber()) {

                return studentList.get(x);

            }
        }
        return null;
    }
    public Student findTopStudent(){

        if(studentList.isEmpty()){

            return null;
        }

        Student student = studentList.get(0);
        double highest = studentList.get(0).getAverage();

        for(int x = 1; x < studentList.size();x++){


            if(studentList.get(x).getAverage() > highest){

                highest = studentList.get(x).getAverage();
                student = studentList.get(x);
            }

        }
        return student;

    }
    public double calculateClassAverage(){


        if(studentList.isEmpty()){

            return -1;
        }

        int size = studentList.size();;

        double total = 0;
        double average = 0;

        for(int x = 0;x < size; x++){

            total += studentList.get(x).getAverage();

        }
        average = total/size;
        return average;
    }
}
