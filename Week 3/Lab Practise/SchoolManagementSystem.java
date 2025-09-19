public class SchoolManagementSystem {
    public static void main(String[] args) {
        // Create Subjects
        Subject[] subjects = new Subject[5];
        subjects[0] = new Subject("MATH101", "Mathematics", 100, 35);
        subjects[1] = new Subject("ENG101", "English", 100, 35);
        subjects[2] = new Subject("SCI101", "Science", 100, 35);
        subjects[3] = new Subject("HIST101", "History", 100, 35);
        subjects[4] = new Subject("GEO101", "Geography", 100, 35);

        // Create Students (with empty marks initially)
        Student[] students = new Student[3];
        students[0] = new Student("S001", "Alice", 10);
        students[1] = new Student("S002", "Bob", 10);
        students[2] = new Student("S003", "Charlie", 10);

        // Create Teachers
        Teacher[] teachers = new Teacher[2];
        teachers[0] = new Teacher("T001", "Mr. Smith", "Mathematics");
        teachers[1] = new Teacher("T002", "Ms. Johnson", "English");

        // Assign grades to students
        System.out.println("Assigning grades:");
        // Teacher 0 assigns math grades
        teachers[0].assignGrades(students[0], subjects[0], 90);
        teachers[0].assignGrades(students[1], subjects[0], 75);
        teachers[0].assignGrades(students[2], subjects[0], 55);

        // Teacher 1 assigns english grades
        teachers[1].assignGrades(students[0], subjects[1], 85);
        teachers[1].assignGrades(students[1], subjects[1], 65);
        teachers[1].assignGrades(students[2], subjects[1], 45);

        // Assign other subject grades (directly for demo)
        students[0].setMark(2, 88);
        students[0].setMark(3, 92);
        students[0].setMark(4, 81);

        students[1].setMark(2, 78);
        students[1].setMark(3, 59);
        students[1].setMark(4, 70);

        students[2].setMark(2, 35);
        students[2].setMark(3, 65);
        students[2].setMark(4, 40);

        // Calculate total, percentage and display results for all students
        System.out.println("\nStudent Results:");
        for (Student s : students) {
            s.calculateTotal();
            s.calculatePercentage();
            s.displayResult();
        }

        // Display teacher info
        System.out.println("\nTeacher Info:");
        for (Teacher t : teachers) {
            t.displayTeacherInfo();
        }

        // Display class statistics
        System.out.println("\nClass Statistics:");
        Student topStudent = Student.getTopStudent(students);
        System.out.println("Top Student: " + topStudent.getStudentName() + " with " + topStudent.getPercentage() + "%");
        System.out.printf("Class Average Percentage: %.2f%%\n", Student.getClassAverage(students));
        System.out.printf("Pass Percentage: %.2f%%\n", Student.getPassPercentage(students));
        System.out.println("Total Teachers: " + Teacher.getTotalTeachers());
    }
}

class Student {
    private String studentId;
    private String studentName;
    private int grade;
    private double[] marks; // 5 subjects
    private double totalMarks;
    private double percentage;

    public Student(String studentId, String studentName, int grade) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.grade = grade;
        this.marks = new double[5];
        this.totalMarks = 0;
        this.percentage = 0;
    }

    public void setMark(int subjectIndex, double mark) {
        if (subjectIndex >= 0 && subjectIndex < marks.length) {
            marks[subjectIndex] = mark;
        }
    }

    public void calculateTotal() {
        double sum = 0;
        for (double m : marks) {
            sum += m;
        }
        this.totalMarks = sum;
    }

    public void calculatePercentage() {
        this.percentage = (totalMarks / (marks.length * 100)) * 100;
    }

    public void displayResult() {
        System.out.printf("Student: %s (%s) | Grade: %d | Total Marks: %.2f | Percentage: %.2f%% | Passed: %s\n",
                studentName, studentId, grade, totalMarks, percentage, isPass() ? "Yes" : "No");
    }

    public boolean isPass() {
        for (double mark : marks) {
            if (mark < 35) return false; // Assuming passMarks=35 for all subjects
        }
        return true;
    }

    // Getters needed for statistics
    public String getStudentName() {
        return studentName;
    }

    public double getPercentage() {
        return percentage;
    }

    // Static methods for class statistics
    public static Student getTopStudent(Student[] students) {
        Student top = students[0];
        for (Student s : students) {
            if (s.getPercentage() > top.getPercentage()) {
                top = s;
            }
        }
        return top;
    }

    public static double getClassAverage(Student[] students) {
        double total = 0;
        for (Student s : students) {
            total += s.getPercentage();
        }
        return total / students.length;
    }

    public static double getPassPercentage(Student[] students) {
        int passed = 0;
        for (Student s : students) {
            if (s.isPass()) passed++;
        }
        return ((double) passed / students.length) * 100;
    }
}

class Teacher {
    private String teacherId;
    private String teacherName;
    private String subject;
    private int studentsHandled;
    private static int totalTeachers = 0;

    public Teacher(String teacherId, String teacherName, String subject) {
        this.teacherId = teacherId;
        this.teacherName = teacherName;
        this.subject = subject;
        this.studentsHandled = 0;
        totalTeachers++;
    }

    public void assignGrades(Student student, Subject subject, double marks) {
        // Find subject index and assign marks
        int index = subject.getSubjectIndex();
        if (index == -1) {
            System.out.println("Subject not found for grade assignment.");
            return;
        }
        student.setMark(index, marks);
        studentsHandled++;
        System.out.printf("Teacher %s assigned %.2f marks to %s in %s.\n",
                teacherName, marks, student.getStudentName(), subject.getSubjectName());
    }

    public void displayTeacherInfo() {
        System.out.printf("Teacher: %s (%s) | Subject: %s | Students Handled: %d\n",
                teacherName, teacherId, subject, studentsHandled);
    }

    public static int getTotalTeachers() {
        return totalTeachers;
    }
}

class Subject {
    private String subjectCode;
    private String subjectName;
    private int maxMarks;
    private int passMarks;

    private static Subject[] allSubjects = new Subject[100];
    private static int subjectCount = 0;

    public Subject(String subjectCode, String subjectName, int maxMarks, int passMarks) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.maxMarks = maxMarks;
        this.passMarks = passMarks;
        allSubjects[subjectCount++] = this;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public int getMaxMarks() {
        return maxMarks;
    }

    public int getPassMarks() {
        return passMarks;
    }

    // Returns the index of this subject in the standard list (for marks array)
    public int getSubjectIndex() {
        for (int i = 0; i < subjectCount; i++) {
            if (allSubjects[i] == this) {
                return i;
            }
        }
        return -1;
    }

    public static Subject[] getAllSubjects() {
        Subject[] subjects = new Subject[subjectCount];
        for (int i = 0; i < subjectCount; i++) {
            subjects[i] = allSubjects[i];
        }
        return subjects;
    }
}
