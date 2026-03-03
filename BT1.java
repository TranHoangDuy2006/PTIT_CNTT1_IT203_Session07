public class BT1 {
    static class Student {
        String studentID;
        String fullName;
        static int totalStudents = 0;

        public Student(String studentID, String fullName) {
            this.studentID = studentID;
            this.fullName = fullName;
            totalStudents++;
        }

        public void displayInfo() {
            System.out.println("Ma sinh vien: " + studentID);
            System.out.println("Ho va ten: " + fullName);
        }

        public static void displayTotalStudents() {
            System.out.println("Tong so sinh vien: " + totalStudents);
        }
    }

    public static void main(String[] args) {
        Student student1 = new Student("S001", "Tran Van C");
        Student student2 = new Student("S002", "Pham Thi D");

        System.out.println("Thong tin sinh vien 1:");
        student1.displayInfo();

        System.out.println();
        System.out.println("Thong tin sinh vien 2:");
        student2.displayInfo();

        System.out.println();
        Student.displayTotalStudents();
    }
}
