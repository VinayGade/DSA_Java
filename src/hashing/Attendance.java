package hashing;

/*
codechef.com / practice / course / 2to3stars

Attendance

Chef is teaching a cooking course. There are N students.
Before each lesson, Chef has to take attendance,
i.e. call out the names of students one by one and
mark which students are present.
 Each student has a first name and a last name.
 In order to save time, Chef wants to call out only the first names of students.
 However, whenever there are multiple students with the same first name,
 Chef has to call out the full names (both first and last names) of
 all these students.

 Help Chef decide, for each student,
 whether he will call out this student's full name or only the first name.
*/

import java.util.*;

public class Attendance {

    static List<String> takeAttendance(List<Name> names){
        List<String> attendance = new ArrayList<>();
        //HashMap<String, Integer> map = new HashMap<>();
        HashMap<String, Boolean> map = new HashMap<>();
        for(Name name: names){
            //String[] splitName = name.split(" ");
            //String firstName = splitName[0];
            //String lastName = splitName[1];
            String firstName = name.getFirstName();
            /*
            if(map.containsKey(firstName)){
                int frequency = map.get(firstName);
                map.put(firstName, frequency + 1);
            }else{
                map.put(firstName, 1);
            }*/
            if(!map.containsKey(firstName)){
                map.put(firstName, false);
            }else{
                map.put(firstName, true);
            }
        }

        for(Name name: names){
            //String[] splitName = name.split(" ");
            //String firstName = splitName[0];
            //String lastName = splitName[1];
            String firstName = name.getFirstName();
            //int frequency = map.get(firstName);
            boolean isRepeated = map.get(firstName);
            /*
            if(frequency == 1) {
                attendance.add(firstName);
            }else{
                attendance.add(name.toString());
            }*/
            if(isRepeated){
                attendance.add(name.toString());
            }else{
                attendance.add(firstName);
            }
        }
        return attendance;
    }

    // concise approach

    static List<String> takeAttendance_optimised(List<Name> names){
        List<String> attendance = new ArrayList<>();
        HashMap<String, Boolean> map = new HashMap<>();
        for(Name name: names){
            String firstName = name.getFirstName();
            if(map.containsKey(firstName)){
                map.put(firstName, true);
            }else{
                map.put(firstName, false);
            }
        }

        for(Name name: names){
            String firstName = name.getFirstName();
            boolean isRepeated = map.get(firstName);
            if(isRepeated){
                attendance.add(name.toString());
            }else{
                attendance.add(firstName);
            }
        }
        return attendance;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while(t-- > 0){
            List<Name> names = new ArrayList<>();
            int n = scanner.nextInt();
            scanner.nextLine();
            for(int i = 0; i < n; i++){
                String string = scanner.nextLine();
                String[] strings = string.split(" ");
                /*
                System.out.println(strings[0]);
                System.out.println(strings[1]);
                 */
                Name name = new Name(strings[0], strings[1]);
                names.add(name);
            }
            List<String> attendance = takeAttendance(names);
            for(String name: attendance){
                System.out.println(name);
            }
        }
        scanner.close();
    }

    static class Name{

        private String firstName;
        private String lastName;

        public Name(){

        }

        public Name(String firstName, String lastName){
            this.firstName = firstName;
            this.lastName = lastName;
        }

        public String getFirstName(){
            return this.firstName;
        }

        public String getLastName(){
            return this.lastName;
        }

        @Override
        public String toString(){
            return this.firstName + " " + this.lastName;
        }
    }
}


/*
  input

 1
6
Ganesh Sawant
vinay gade
Vilas jadhav
Rahul mahadik
Ganesh More
Rahul Maurya


output:

Ganesh Sawant
vinay
Vilas
Rahul
Ganesh More
Rahul Maurya
* */

