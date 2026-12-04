import java.util.ArrayList;

public class Student {

    private String name;
    private int studentNumber;
    private ArrayList<Integer> marks;

    public Student(String name,int studentNumber){

        this.name = name;
        this.studentNumber = studentNumber;

        this.marks = new ArrayList<>();

    }

    public void addMark(int mark){

        if(mark < 0 || mark > 100){

            System.out.println("Invalid mark.");
            return;
        }

        marks.add(mark);
    }
    public double getAverage(){

        if(marks.isEmpty()){

            System.out.println("Empty list");
            return 0;
        }

        double total = 0;
        for(int x = 0; x < marks.size();x++){

            total += marks.get(x);
        }

        double average = total/marks.size();
        return average;
    }
    public int getHighestMark(){


        if(marks.isEmpty()){

            return 0;
        }
        int highest = marks.get(0);

        for(int x = 1; x < marks.size();x++){

            if(marks.get(x)>highest){

                highest = marks.get(x);
            }
        }

        return highest;
    }
    public boolean hasPassed(){

        if(marks.isEmpty()){

            return false;
        }

        if(getAverage() >= 50){

            return true;
        }

        return false;
    }
    public int getLowestMark(){

        if(marks.isEmpty()){

            return -1;
        }

        int size = marks.size();

        int lowestMark = marks.get(0);

        for(int x = 1; x < size; x++){

            if(marks.get(x) < lowestMark){

                lowestMark = marks.get(x);
            }

        }
        return lowestMark;
    }

    @Override
    public String toString() {

        if(marks.isEmpty()){

            return "Name: "+name + "," + " Student number: "+studentNumber+" No marks available";
        }

        return "Student name: "+name+" Student number: "+studentNumber+" Average mark: "+getAverage()+" Highest mark: "+getHighestMark()+" Lowest mark: "+getLowestMark()+" Pass or fail status: "+(hasPassed() ? "Passed" : "Failed");
    }

    public String getName() {
        return name;
    }

    public int getStudentNumber() {
        return studentNumber;
    }
}
