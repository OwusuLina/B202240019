public class StudentInfo {
    public static void main(String[] args) {
        Scanner input = new Scanner(system.in);

        //collect student information
        System.out.println("Enter Full Name:");
        String fullName = input.nextLine();

        System.out.println("Enter Index Number:");
        String indexNumber = input.nextLine();

        System.out.println("Enter Age:");
        int age = input.nextLine();
        input.nextLine();

        System.out.println("Enter Gender:");
        String gender = input.nextLine();

        System.out.println("Enter Department:");
        String department = input.nextLine();

        System.out.println("Enter Level:");
        int level = input.nextLine();

        System.out.println("Enter GPA");
        double gpa = input.nextDouble();

        //Determine Adult Status
        String adultStatus;
        if (age >= 18) {
            adultStatus = "Yes";
        } else {
            adultStatus = "No";
        }
        // Determine Academic Classification
        String academicClass;

        if (gpa >= 3.5 && gpa <= 4.0) {
            academicClass = "First Class";
        } else if (gpa >= 3.0) {
            academicClass = "Second Class Upper";
        } else if (gpa >= 2.5) {
            academicClass = "Second Class Lower";
        } else {
            academicClass = "Pass";
        }
        //Determine Student Profile
        System.out.println("\----STUDENT PROFILE-----");
        System.out.println("Name: " + fullName);
        System.out.println("Index:" + indexNumber);
        System.out.println("Age:" + age);
        System.out.println("Gender:" + gender);
        System.out.println("Department:" + department);
        System.out.println("Level:" + level);
        System.out.println("GPA:%.2F%N", gpa);
        System.out.println("Adult Status:" + adultStatus);
        System.out.println("AcademicClass:" + academicClass);
        System.out.println("-----------");
        input.close();
    }

}
