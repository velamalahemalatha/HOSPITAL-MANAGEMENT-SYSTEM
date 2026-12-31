import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

public class HospitalManagementSystem extends JFrame {

    // Java Collection Framework
    ArrayList<Patient> patients = new ArrayList<Patient>();
    ArrayList<Doctor> doctors = new ArrayList<Doctor>();

    HashMap<Integer, Patient> patientMap =
            new HashMap<Integer, Patient>();

    HashMap<Integer, Doctor> doctorMap =
            new HashMap<Integer, Doctor>();

    DefaultTableModel patientModel;
    DefaultTableModel doctorModel;

    JTextField pid, pname, page, pdisease;
    JTextField did, dname, dspecial;

    // Patient Class
    static class Patient {
        int id, age;
        String name, disease;

        Patient(int id, String name, int age, String disease) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.disease = disease;
        }
    }

    // Doctor Class
    static class Doctor {
        int id;
        String name, specialization;

        Doctor(int id, String name, String specialization) {
            this.id = id;
            this.name = name;
            this.specialization = specialization;
        }
    }

    // Constructor
    public HospitalManagementSystem() {

        setTitle("Hospital Management System");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        // ================= PATIENT PANEL =================

        JPanel patientPanel = new JPanel(new BorderLayout(10, 10));

        JPanel pForm = new JPanel(new GridLayout(4, 2, 10, 10));
        pForm.setBorder(BorderFactory.createTitledBorder(
                "Patient Details"));

        pid = new JTextField();
        pname = new JTextField();
        page = new JTextField();
        pdisease = new JTextField();

        pForm.add(new JLabel("Patient ID:"));
        pForm.add(pid);

        pForm.add(new JLabel("Patient Name:"));
        pForm.add(pname);

        pForm.add(new JLabel("Age:"));
        pForm.add(page);

        pForm.add(new JLabel("Disease:"));
        pForm.add(pdisease);

        JButton addPatient = new JButton("Add Patient");
        JButton searchPatient = new JButton("Search Patient");
        JButton deletePatient = new JButton("Delete Patient");
        JButton viewPatients = new JButton("View All");
        JButton clearPatient = new JButton("Clear");

        JPanel pButtons = new JPanel();

        pButtons.add(addPatient);
        pButtons.add(searchPatient);
        pButtons.add(deletePatient);
        pButtons.add(viewPatients);
        pButtons.add(clearPatient);

        JPanel pTop = new JPanel(new BorderLayout(5, 5));
        pTop.add(pForm, BorderLayout.CENTER);
        pTop.add(pButtons, BorderLayout.SOUTH);

        patientModel = new DefaultTableModel(
                new String[]{"ID", "Name", "Age", "Disease"}, 0);

        JTable patientTable = new JTable(patientModel);

        patientPanel.add(pTop, BorderLayout.NORTH);
        patientPanel.add(new JScrollPane(patientTable),
                BorderLayout.CENTER);

        // Add Patient
        addPatient.addActionListener(e -> {
            try {
                int id = Integer.parseInt(pid.getText().trim());
                String name = pname.getText().trim();
                int age = Integer.parseInt(page.getText().trim());
                String disease = pdisease.getText().trim();

                if (name.isEmpty() || disease.isEmpty()
                        || age < 1 || age > 120) {
                    JOptionPane.showMessageDialog(this,
                            "Enter valid patient details!");
                    return;
                }

                if (patientMap.containsKey(id)) {
                    JOptionPane.showMessageDialog(this,
                            "Patient ID already exists!");
                    return;
                }

                Patient p = new Patient(id, name, age, disease);

                patients.add(p);
                patientMap.put(id, p);

                refreshPatients();

                JOptionPane.showMessageDialog(this,
                        "Patient Added Successfully!");

                clearPatientFields();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Enter valid ID and Age!");
            }
        });

        // Search Patient
        searchPatient.addActionListener(e -> {
            try {
                int id = Integer.parseInt(pid.getText().trim());

                Patient p = patientMap.get(id);

                if (p != null) {
                    pname.setText(p.name);
                    page.setText(String.valueOf(p.age));
                    pdisease.setText(p.disease);

                    JOptionPane.showMessageDialog(this,
                            "Patient Found!");
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Patient Not Found!");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Enter a valid Patient ID!");
            }
        });

        // Delete Patient
        deletePatient.addActionListener(e -> {
            try {
                int id = Integer.parseInt(pid.getText().trim());

                Patient p = patientMap.remove(id);

                if (p != null) {
                    patients.remove(p);
                    refreshPatients();
                    clearPatientFields();

                    JOptionPane.showMessageDialog(this,
                            "Patient Deleted Successfully!");
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Patient Not Found!");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Enter a valid Patient ID!");
            }
        });

        viewPatients.addActionListener(e -> refreshPatients());

        clearPatient.addActionListener(e -> clearPatientFields());

        // ================= DOCTOR PANEL =================

        JPanel doctorPanel = new JPanel(new BorderLayout(10, 10));

        JPanel dForm = new JPanel(new GridLayout(3, 2, 10, 10));
        dForm.setBorder(BorderFactory.createTitledBorder(
                "Doctor Details"));

        did = new JTextField();
        dname = new JTextField();
        dspecial = new JTextField();

        dForm.add(new JLabel("Doctor ID:"));
        dForm.add(did);

        dForm.add(new JLabel("Doctor Name:"));
        dForm.add(dname);

        dForm.add(new JLabel("Specialization:"));
        dForm.add(dspecial);

        JButton addDoctor = new JButton("Add Doctor");
        JButton viewDoctors = new JButton("View Doctors");
        JButton clearDoctor = new JButton("Clear");

        JPanel dButtons = new JPanel();

        dButtons.add(addDoctor);
        dButtons.add(viewDoctors);
        dButtons.add(clearDoctor);

        JPanel dTop = new JPanel(new BorderLayout(5, 5));
        dTop.add(dForm, BorderLayout.CENTER);
        dTop.add(dButtons, BorderLayout.SOUTH);

        doctorModel = new DefaultTableModel(
                new String[]{"Doctor ID", "Doctor Name",
                    "Specialization"}, 0);

        JTable doctorTable = new JTable(doctorModel);

        doctorPanel.add(dTop, BorderLayout.NORTH);
        doctorPanel.add(new JScrollPane(doctorTable),
                BorderLayout.CENTER);

        // Add Doctor
        addDoctor.addActionListener(e -> {
            try {
                int id = Integer.parseInt(did.getText().trim());
                String name = dname.getText().trim();
                String specialization = dspecial.getText().trim();

                if (name.isEmpty() || specialization.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Enter all doctor details!");
                    return;
                }

                if (doctorMap.containsKey(id)) {
                    JOptionPane.showMessageDialog(this,
                            "Doctor ID already exists!");
                    return;
                }

                Doctor d = new Doctor(id, name, specialization);

                doctors.add(d);
                doctorMap.put(id, d);

                refreshDoctors();

                JOptionPane.showMessageDialog(this,
                        "Doctor Added Successfully!");

                clearDoctorFields();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Enter a valid Doctor ID!");
            }
        });

        viewDoctors.addActionListener(e -> refreshDoctors());

        clearDoctor.addActionListener(e -> clearDoctorFields());

        // Add Tabs
        tabs.addTab("Patient Management", patientPanel);
        tabs.addTab("Doctor Management", doctorPanel);

        add(tabs);

        setVisible(true);
    }

    // Display Patient Details
    void refreshPatients() {
        patientModel.setRowCount(0);

        for (Patient p : patients) {
            patientModel.addRow(new Object[]{
                p.id, p.name, p.age, p.disease
            });
        }
    }

    // Display Doctor Details
    void refreshDoctors() {
        doctorModel.setRowCount(0);

        for (Doctor d : doctors) {
            doctorModel.addRow(new Object[]{
                d.id, d.name, d.specialization
            });
        }
    }

    // Clear Patient Fields
    void clearPatientFields() {
        pid.setText("");
        pname.setText("");
        page.setText("");
        pdisease.setText("");
    }

    // Clear Doctor Fields
    void clearDoctorFields() {
        did.setText("");
        dname.setText("");
        dspecial.setText("");
    }

    // Main Method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new HospitalManagementSystem();
            }
        });
    }
}