//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    StudentManagementSystem sms = new StudentManagementSystem();

    System.out.println("===== ALL STUDENTS =====");
    sms.displayAllStudents();

    System.out.println("\n===== SEARCH STUDENT =====");

    Student student = sms.searchStudent(333);

    if(student != null) {
        System.out.println(student);
    } else {
        System.out.println("Student not found.");
    }

    System.out.println("\n===== SEARCH NON-EXISTING STUDENT =====");

    Student student2 = sms.searchStudent(999);

    if(student2 != null) {
        System.out.println(student2);
    } else {
        System.out.println("Student not found.");
    }

    System.out.println("\n===== TOP STUDENT =====");

    Student topStudent = sms.findTopStudent();

    if(topStudent != null) {
        System.out.println(topStudent);
    } else {
        System.out.println("No students available.");
    }

    System.out.println("\n===== CLASS AVERAGE =====");

    System.out.println("Class average: " + sms.calculateClassAverage());

}

