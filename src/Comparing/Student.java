package Comparing;

public class Student implements Comparable<Student> {
    private int rollno;
    private float marks;
    Student(int rollno , float marks){
        this.rollno=rollno;
        this.marks=marks;
    }

    @Override
    public String toString() {
        return marks+"----"+rollno+"";
    }

    @Override
    public int compareTo(Student o) {
        int diff = (int) (this.marks-o.marks);
        return diff;
    }
}
