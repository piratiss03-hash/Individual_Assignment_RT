import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Map;

public class UniversityCourseRegistrationSystem {
    public static void main(String[] args){

        //Task 1: ConcurrentList
        System.out.println("Task 1 : Concurrent List (CopyOnWriteArayList) ");
        CopyOnWriteArrayList<String> registrationRecordList = new CopyOnWriteArrayList<>();

        //Add at least 50 course regsitrations records
        for(int i= 1; i<=53; i++){
            registrationRecordList.add("STIWK3014-STUDENT" + String.format("%03d", i));
             }
        //Display all registrations records
        System.out.println("All Rgegistrations records: "+ registrationRecordList);

        //Display the total number of registration requests
        System.out.println("Total registration requests (size): " + registrationRecordList.size());

        //Check whether a specific course exists in the list
        String checkCourse = "STIWK3014-Student025";
        System.out.println("Does it '"+ checkCourse +"'exist? "+ registrationRecordList.contains(checkCourse));

        //Retrieve and display the registration record at index position 10
        System.out.println("Registration record at index 10: "+ registrationRecordList.get(10));
        System.out.println();




        //Task 2:Concurrent Set
        System.out.println("Task 2: Concurrent Set");

        //Creating a Concurrent Set using ConcurrentHashMap's KeySet view
        Set<String> courseCodeSet = ConcurrentHashMap.newKeySet();

        //Add course codes into the Set
        courseCodeSet.add("STIWK3014");
        courseCodeSet.add("STIA2024");
        courseCodeSet.add("STIK3024");
        courseCodeSet.add("STID3014");

        //Attempt to add duplicate course codes
        System.out.println("Attempt to add duplicate 'STIWK3014'...");
        boolean addedDuplicate = courseCodeSet.add("STIWK3014");
        System.out.println("Duplicate successfully added? "+ addedDuplicate);

        //Display all unique course codes
        System.out.println("Unique course codes: " + courseCodeSet);

        //Check whether a course code exists
        System.out.println("Does 'STIA2024' exist? " + courseCodeSet.contains("STIA2024"));

        //Remove one course code
        courseCodeSet.remove("STID3014");
        System.out.println("After remove 'STID3014', size is: " + courseCodeSet.size());
        System.out.println("Remaining course code: " + courseCodeSet);
        System.out.println();





        //Task 3: Concurrent Map
        System.out.println("TASK 3: Concurrent Map ");
        ConcurrentHashMap<String, String> StudentCourseMap = new ConcurrentHashMap<>();

        //Add at least 50 student-course records (Key: Student ID, Value: Course Code)
        String[] studentCourse = {"STIWK3014", "STIA2024","STIK3024","STID3014"};
        for (int i =1; i <= 55; i++){
            String studentId = "UUM" + String.format("%03d", i);
            String courseCode = studentCourse[i% studentCourse.length];
            StudentCourseMap.put(studentId, courseCode);

        }

        //Retrieve the course registered by a specific student
        String targetStudent = "UUM015";
        System.out.println("Course Registered by " + targetStudent + ": " + StudentCourseMap.get(targetStudent));

        //Update the course of a student
        System.out.println("Update course for UUM015....");
        StudentCourseMap.replace("UUM015", "STIK3024");
        System.out.println("New course code for UUM015: " + StudentCourseMap.get("UUM015"));

        //Check whether a student ID exists
        System.out.println("Does student ID 'UUM040' exist? " + StudentCourseMap.containsKey("UUM040"));

        //Remove a student registration
        StudentCourseMap.remove("UUM055");
        System.out.println("Remove Student 'UUM055'. Total records now: " + StudentCourseMap.size());

        //Display all registrations
        System.out.println("All Student-Course Registration");
        StudentCourseMap.forEach((key, val) -> System.out.println(" Student ID: " + key + "-> Course " + val));





        //Task 4: Concurrent Queue
        System.out.println(" TASK 4: Concurrent Queue (ConcurrentLinkedQueue)");
        ConcurrentLinkedQueue<String> registrationQueue = new ConcurrentLinkedQueue<>();

        //Add registration requests into the queue
        registrationQueue.offer("Req-UUM001-Add");
        registrationQueue.offer("Req-UUM002-Drop");
        registrationQueue.offer("Req-UUM003-Add");
        registrationQueue.offer("Req-UUM004-Add");

        //Display the first request waiting to be processed
        System.out.println("First request waiting: " + registrationQueue.peek());

        //Process and remove requests one by one until the queue is empty
        System.out.println("Processing queue elements: ");
        while(!registrationQueue.isEmpty()){
            String processedElement = registrationQueue.poll();
            System.out.println(" Processed and Removed: " + processedElement);
        }
        System.out.println("Is queue is empty? " + registrationQueue.isEmpty());
        System.out.println();





    }
}
