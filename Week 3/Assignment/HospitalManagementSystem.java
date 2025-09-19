import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class HospitalManagementSystem {

    public static void main(String[] args) {
        // Set hospital name
        Hospital.setHospitalName("CityCare Hospital");

        // Create doctors
        Doctor d1 = new Doctor("D001", "Dr. Alice", "Cardiology", new String[]{"9:00", "10:00", "11:00"}, 200.0);
        Doctor d2 = new Doctor("D002", "Dr. Bob", "Neurology", new String[]{"14:00", "15:00"}, 250.0);

        // Create patients
        Patient p1 = new Patient("P001", "John Doe", 45, "Male", "555-1234", new String[]{"Hypertension"}, new String[]{});
        Patient p2 = new Patient("P002", "Jane Smith", 30, "Female", "555-5678", new String[]{"Asthma"}, new String[]{});

        // Schedule appointments
        Appointment appt1 = Appointment.scheduleAppointment(p1, d1, "2025-09-10", "9:00", AppointmentType.CONSULTATION);
        Appointment appt2 = Appointment.scheduleAppointment(p2, d2, "2025-09-10", "14:00", AppointmentType.FOLLOW_UP);

        // Display appointments
        appt1.displayAppointmentInfo();
        appt2.displayAppointmentInfo();

        // Generate bills
        appt1.generateBill();
        appt2.generateBill();

        // Update treatments
        p1.updateTreatment("Blood Pressure medication");
        p1.updateTreatment("Regular exercise");
        p2.updateTreatment("Inhaler usage");

        // Discharge patient p1
        p1.dischargePatient();

        // Cancel appointment 2
        appt2.cancelAppointment();

        // Generate hospital report
        Hospital.generateHospitalReport();

        // Doctor utilization report
        Hospital.getDoctorUtilization();

        // Patient statistics
        Hospital.getPatientStatistics();
    }
}

// Appointment types with different billing multipliers
enum AppointmentType {
    CONSULTATION(1.0),
    FOLLOW_UP(0.75),
    EMERGENCY(1.5);

    private final double billingMultiplier;

    AppointmentType(double billingMultiplier) {
        this.billingMultiplier = billingMultiplier;
    }

    public double getBillingMultiplier() {
        return billingMultiplier;
    }
}

class Patient {
    private String patientId;
    private String patientName;
    private int age;
    private String gender;
    private String contactInfo;
    private List<String> medicalHistory;
    private List<String> currentTreatments;

    // Static
    private static int totalPatients = 0;

    public Patient(String patientId, String patientName, int age, String gender, String contactInfo,
                   String[] medicalHistory, String[] currentTreatments) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.contactInfo = contactInfo;
        this.medicalHistory = new ArrayList<>();
        for (String mh : medicalHistory) this.medicalHistory.add(mh);
        this.currentTreatments = new ArrayList<>();
        for (String ct : currentTreatments) this.currentTreatments.add(ct);
        totalPatients++;
    }

    public void updateTreatment(String treatment) {
        currentTreatments.add(treatment);
        System.out.println("Updated treatments for " + patientName + ": " + treatment);
    }

    public void dischargePatient() {
        currentTreatments.clear();
        System.out.println(patientName + " has been discharged. Treatments cleared.");
    }

    public String getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public static int getTotalPatients() {
        return totalPatients;
    }

    public void displayPatientInfo() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Contact: " + contactInfo);
        System.out.println("Medical History: " + medicalHistory);
        System.out.println("Current Treatments: " + currentTreatments);
        System.out.println();
    }
}

class Doctor {
    private String doctorId;
    private String doctorName;
    private String specialization;
    private String[] availableSlots;
    private int patientsHandled;
    private double consultationFee;

    // Static
    private static int totalDoctors = 0;
    private static List<Doctor> doctorsList = new ArrayList<>();

    public Doctor(String doctorId, String doctorName, String specialization, String[] availableSlots, double consultationFee) {
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.availableSlots = availableSlots;
        this.consultationFee = consultationFee;
        this.patientsHandled = 0;
        totalDoctors++;
        doctorsList.add(this);
    }

    public boolean isSlotAvailable(String time) {
        for (String slot : availableSlots) {
            if (slot.equals(time)) return true;
        }
        return false;
    }

    public void incrementPatientsHandled() {
        patientsHandled++;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public int getPatientsHandled() {
        return patientsHandled;
    }

    public static List<Doctor> getDoctorsList() {
        return doctorsList;
    }

    public void displayDoctorInfo() {
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Name: " + doctorName);
        System.out.println("Specialization: " + specialization);
        System.out.println("Available Slots: ");
        for (String slot : availableSlots) {
            System.out.print(slot + " ");
        }
        System.out.println("\nPatients Handled: " + patientsHandled);
        System.out.println("Consultation Fee: $" + consultationFee);
        System.out.println();
    }
}

class Appointment {
    private String appointmentId;
    private Patient patient;
    private Doctor doctor;
    private String appointmentDate;
    private String appointmentTime;
    private String status;
    private AppointmentType appointmentType;
    private double billAmount;

    // Static
    private static int totalAppointments = 0;
    private static List<Appointment> appointmentsList = new ArrayList<>();

    private Appointment(Patient patient, Doctor doctor, String appointmentDate, String appointmentTime, AppointmentType type) {
        this.appointmentId = generateAppointmentId();
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.status = "Scheduled";
        this.appointmentType = type;
        this.billAmount = 0;
        totalAppointments++;
    }

    // Factory method for scheduling
    public static Appointment scheduleAppointment(Patient patient, Doctor doctor, String date, String time, AppointmentType type) {
        if (!doctor.isSlotAvailable(time)) {
            System.out.println("Appointment slot " + time + " is not available for Dr. " + doctor.getDoctorName());
            return null;
        }
        Appointment appt = new Appointment(patient, doctor, date, time, type);
        appointmentsList.add(appt);
        doctor.incrementPatientsHandled();
        System.out.println("Appointment scheduled: " + appt.appointmentId + " for patient " + patient.getPatientName() + " with Dr. " + doctor.getDoctorName() + " on " + date + " at " + time);
        return appt;
    }

    public void cancelAppointment() {
        if ("Cancelled".equalsIgnoreCase(status)) {
            System.out.println("Appointment " + appointmentId + " is already cancelled.");
            return;
        }
        status = "Cancelled";
        System.out.println("Appointment " + appointmentId + " has been cancelled.");
    }

    public void generateBill() {
        billAmount = doctor.getConsultationFee() * appointmentType.getBillingMultiplier();
        Hospital.addRevenue(billAmount);
        System.out.printf("Generated bill for appointment %s: $%.2f\n", appointmentId, billAmount);
    }

    public void displayAppointmentInfo() {
        System.out.println("Appointment ID: " + appointmentId);
        System.out.println("Patient: " + patient.getPatientName());
        System.out.println("Doctor: " + doctor.getDoctorName());
        System.out.println("Date: " + appointmentDate + ", Time: " + appointmentTime);
        System.out.println("Status: " + status);
        System.out.println("Appointment Type: " + appointmentType);
        System.out.printf("Bill Amount: $%.2f\n", billAmount);
        System.out.println();
    }

    private static String generateAppointmentId() {
        return "APPT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public static int getTotalAppointments() {
        return totalAppointments;
    }

    public static List<Appointment> getAppointmentsList() {
        return appointmentsList;
    }
}

class Hospital {
    private static String hospitalName;
    private static int totalPatients;
    private static int totalAppointments;
    private static double totalRevenue;

    public static void setHospitalName(String name) {
        hospitalName = name;
    }

    public static void addRevenue(double amount) {
        totalRevenue += amount;
    }

    public static void generateHospitalReport() {
        System.out.println("\n--- Hospital Report ---");
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Total Patients: " + Patient.getTotalPatients());
        System.out.println("Total Appointments: " + Appointment.getTotalAppointments());
        System.out.printf("Total Revenue: $%.2f\n", totalRevenue);
        System.out.println("-----------------------\n");
    }

    public static void getDoctorUtilization() {
        System.out.println("--- Doctor Utilization Report ---");
        for (Doctor d : Doctor.getDoctorsList()) {
            System.out.printf("Dr. %s - Patients Handled: %d\n", d.getDoctorName(), d.getPatientsHandled());
        }
        System.out.println();
    }

    public static void getPatientStatistics() {
        System.out.println("--- Patient Statistics ---");
        System.out.println("Total patients currently in system: " + Patient.getTotalPatients());
        System.out.println("Total appointments booked: " + Appointment.getTotalAppointments());
        System.out.println();
    }
}
