package array.math;

import java.util.ArrayList;
import java.util.List;

public class GradingStudents {
    public static List<Integer> gradingStudents(List<Integer> grades) {

        List<Integer> finalGrades = new ArrayList<>();

        for(int grade: grades){
            int finalGrade = 0;
            if(grade < 38){
                finalGrades.add(grade);
            }
            else if(grade % 5 != 0){
                int lsd = grade % 10;
                int diff = 0;
                if(lsd > 5){
                    diff = 10 - lsd;
                }else{
                    diff = 5 - lsd;
                }
                if(diff < 3){
                    finalGrade = grade + diff;
                    finalGrades.add(finalGrade);
                }else{
                    finalGrades.add(grade);
                }

            } else {
                finalGrades.add(grade);
            }
        }
        return finalGrades;
    }

    public static void main(String[] args) {

        List<Integer> grades = new ArrayList<>();
        grades.add(73);
        grades.add(67);
        grades.add(38);
        grades.add(33);

        List<Integer> finalGrades = gradingStudents(grades);

        for(int grade: finalGrades){
            System.out.print(grade+" ");
        }

    }

}
