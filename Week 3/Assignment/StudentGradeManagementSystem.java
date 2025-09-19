import java.util.*;

public class StudentGradeManagementSystem {
    public static void main(String[] args) {
        // Set school info and grading scale
        Student.setSchoolName("Springfield High School");
        Student.setGradingScale(new String[]{"A", "B", "C", "D", "F"});
        Student.setPassPercentage(60.0);

        // Define subjects
        Subject math = new Subject("MATH101", "Mathematics", 4, "Mr. Newton");
        Subject eng = new Subject("ENG102", "English", 3, "Ms. Austen");
        Subject sci = new Subject("SCI103", "Science", 4, "Dr. Curie");
        Subject hist = new Subject("HIST104", "History", 2, "Mr. Churchill");
        Subject geo = new Subject("GEO105", "Geography", 3, "Ms. Earhart");

        Subject[] allSubjects = new Subject[]{math, eng, sci, hist, geo};
        String[] subjectNames = Arrays.stream(allSubjects).map(Subject::getSubjectName).toArray(String[]::new);

        // Create students
        Student[] students = new Student[]{
                new Student("S001", "Alice Johnson", "10A", subjectNames),
                new Student("S002", "Bob Smith", "10A", subjectNames),
                new Student("S003", "Charlie Brown", "10B", subjectNames),
                new Student("S004", "Diana Prince", "10B", subjectNames),
                new Student("S005", "Ethan Hunt", "10A", subjectNames)
        };

        // Add marks for students (subjectName, marks)
        students[0].addMarks("Mathematics", 85);
        students[0].addMarks("English", 78);
        students[0].addMarks("Science", 92);
        students[0].addMarks("History", 74);
        students[0].addMarks("Geography", 81);

        students[1].addMarks("Mathematics", 58);
        students[1].addMarks("English", 65);
        students[1].addMarks("Science", 70);
        students[1].addMarks("History", 60);
        students[1].addMarks("Geography", 55);

        students[2].addMarks("Mathematics", 90);
        students[2].addMarks("English", 88);
        students[2].addMarks("Science", 95);
        students[2].addMarks("History", 85);
        students[2].addMarks("Geography", 89);

        students[3].addMarks("Mathematics", 72);
        students[3].addMarks("English", 80);
        students[3].addMarks("Science", 77);
        students[3].addMarks("History", 70);
        students[3].addMarks("Geography", 75);

        students[4].addMarks("Mathematics", 50);
        students[4].addMarks("English", 45);
        students[4].addMarks("Science", 55);
        students[4].addMarks("History", 60);
        students[4].addMarks("Geography", 58);

        // Calculate GPA and generate report cards for each student
        for (Student s : students) {
            s.calculateGPA();
            s.generateReportCard();
            System.out.println("Promotion Eligible? " + (s.checkPromotionEligibility() ? "Yes" : "No"));
            System.out.println("-------------------------------------------------");
        }

        // Generate class averages
        System.out.println("\n--- Class Averages ---");
        Map<String, Double> classAverages = Student.calculateClassAverage(students);
        for (String subject : classAverages.keySet()) {
            System.out.printf("%s : %.2f%%\n", subject, classAverages.get(subject));
        }

        // Get top 3 performers
        System.out.println("\n--- Top 3 Performers ---");
        Student[] topStudents = Student.getTopPerformers(students, 3);
        for (Student top : topStudents) {
            System.out.printf("%s (%s) - GPA: %.2f\n", top.getStudentName(), top.getStudentId(), top.getGpa());
        }

        // Generate school report
        System.out.println("\n--- School Report ---");
        Student.generateSchoolReport(students);
    }
}

class Student {
    private String studentId;
    private String studentName;
    private String className;
    private String[] subjects;
    private double[] marks;
    private double gpa;

    private static int totalStudents = 0;
    private static String schoolName;
    private static String[] gradingScale; // e.g. A, B, C, D, F
    private static double passPercentage;

    // Grade cutoffs corresponding to gradingScale (A: 90-100, B: 80-89, etc.)
    private static final double[] gradeCutoffs = {90, 80, 70, 60, 0};

    public Student(String studentId, String studentName, String className, String[] subjects) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.className = className;
        this.subjects = subjects;
        this.marks = new double[subjects.length];
        Arrays.fill(this.marks, -1); // -1 indicates no marks yet
        totalStudents++;
    }

    public String getStudentId() {
        return studentId;
    }
    public String getStudentName() {
        return studentName;
    }
    public String getClassName() {
        return className;
    }
    public double getGpa() {
        return gpa;
    }

    // Add marks for a subject
    public void addMarks(String subject, double mark) {
        for (int i = 0; i < subjects.length; i++) {
            if (subjects[i].equalsIgnoreCase(subject)) {
                marks[i] = mark;
                return;
            }
        }
        System.out.println("Subject " + subject + " not found for student " + studentName);
    }

    // Calculate GPA based on marks
    public void calculateGPA() {
        double totalPoints = 0;
        int count = 0;
        for (double mark : marks) {
            if (mark >= 0) { // valid mark
                totalPoints += getGradePoint(mark);
                count++;
            }
        }
        gpa = count == 0 ? 0 : totalPoints / count;
    }

    private double getGradePoint(double mark) {
        // Assuming A=4, B=3, C=2, D=1, F=0
        for (int i = 0; i < gradingScale.length; i++) {
            if (mark >= gradeCutoffs[i]) {
                return 4 - i;
            }
        }
        return 0;
    }

    // Generate report card
    public void generateReportCard() {
        System.out.println("Report Card for " + studentName + " (" + studentId + ")");
        System.out.println("Class: " + className);
        System.out.println("Subject Marks:");
        for (int i = 0; i < subjects.length; i++) {
            if (marks[i] >= 0) {
                String grade = getGrade(marks[i]);
                System.out.printf("%-15s: %.2f%% Grade: %s\n", subjects[i], marks[i], grade);
            } else {
                System.out.printf("%-15s: No marks\n", subjects[i]);
            }
        }
        System.out.printf("GPA: %.2f\n", gpa);
    }

    // Determine letter grade based on mark
    private String getGrade(double mark) {
        for (int i = 0; i < gradingScale.length; i++) {
            if (mark >= gradeCutoffs[i]) {
                return gradingScale[i];
            }
        }
        return "F";
    }

    // Check if student passed all subjects with >= passPercentage
    public boolean checkPromotionEligibility() {
        for (double mark : marks) {
            if (mark < passPercentage) {
                return false;
            }
        }
        return true;
    }

    // Static setters
    public static void setSchoolName(String name) {
        schoolName = name;
    }

    public static void setGradingScale(String[] scale) {
        gradingScale = scale;
    }

    public static void setPassPercentage(double pass) {
        passPercentage = pass;
    }

    // Calculate class average per subject across students
    public static Map<String, Double> calculateClassAverage(Student[] students) {
        Map<String, Double> averages = new LinkedHashMap<>();
        if (students.length == 0) return averages;

        String[] subjects = students[0].subjects;
        int nSubjects = subjects.length;

        for (int i = 0; i < nSubjects; i++) {
            double total = 0;
            int count = 0;
            for (Student s : students) {
                if (s.marks[i] >= 0) {
                    total += s.marks[i];
                    count++;
                }
            }
            averages.put(subjects[i], count == 0 ? 0 : total / count);
        }
        return averages;
    }

    // Return top N students by GPA
    public static Student[] getTopPerformers(Student[] students, int count) {
        Arrays.sort(students, (a, b) -> Double.compare(b.gpa, a.gpa));
        return Arrays.copyOfRange(students, 0, Math.min(count, students.length));
    }

    // Generate overall school report
    public static void generateSchoolReport(Student[] students) {
        System.out.println("School: " + schoolName);
        System.out.println("Total Students: " + totalStudents);

        Map<String, Double> averages = calculateClassAverage(students);
        System.out.println("\nSubject-wise Average Marks:");
        averages.forEach((subject, avg) -> System.out.printf("%-15s : %.2f%%\n", subject, avg));

        double passCount = 0;
        for (Student s : students) {
            if (s.checkPromotionEligibility()) passCount++;
        }
        double passRate = (passCount * 100) / totalStudents;
        System.out.printf("\nPromotion Pass Rate: %.2f%%\n", passRate);

        System.out.println("\nTop Performers:");
        Student[] top = getTopPerformers(students, Math.min(5, students.length));
        for (Student s : top) {
            System.out.printf("%s (%s) - GPA: %.2f\n", s.studentName, s.studentId, s.gpa);
        }
    }
}

class Subject {
    private String subjectCode;
    private String subjectName;
    private int credits;
    private String instructor;

    public Subject(String subjectCode, String subjectName, int credits, String instructor) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.credits = credits;
        this.instructor = instructor;
    }

    public String getSubjectCode() {
        return subjectCode;
    }
    public String getSubjectName() {
        return subjectName;
    }
    public int getCredits() {
        return credits;
    }
    public String getInstructor() {
        return instructor;
    }
}
