package Comparing;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Student stud1 = new Student(3,95.5f);
        Student stud2 = new Student(4,20);
        Student stud3 = new Student(2,80);

        Student[] list = {stud1,stud2,stud3};
        Arrays.sort(list);
        System.out.println(Arrays.toString(list));
        System.out.println(stud1.compareTo(stud2));
        if(stud1.compareTo(stud2)>0){
            System.out.println("student 1 has great marks");
        }


    }
}
