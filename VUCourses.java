package vupay;

import javax.swing.JOptionPane;

public class VUCourses {

    public static void main(String[] args) {

        // Variable declarations
        String moduleCode;
        String moduleName = "";
        int tuition = 0;

        // Prompt user using dialog box
        moduleCode = JOptionPane.showInputDialog(
                null,
                "Enter Module Code (BSF, BIT, BCS, BCE):",
                "VUPay",
                JOptionPane.QUESTION_MESSAGE);

        if (moduleCode == null) {
            return; // User pressed cancel
        }

        // Convert input to uppercase
        moduleCode = moduleCode.toUpperCase();

        // Decision structure
        switch (moduleCode) {
            case "BSF":
                moduleName = "BSc. Software Engineering";
                tuition = 900000;
                break;

            case "BIT":
                moduleName = "BSc. Information Technology";
                tuition = 750000;
                break;

            case "BCS":
                moduleName = "BSc. Computer Science";
                tuition = 800000;
                break;

            case "BCE":
                moduleName = "BSc. Computer Engineering";
                tuition = 950000;
                break;

            default:
                JOptionPane.showMessageDialog(
                        null,
                        "Wrong Module Code details",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
        }

        // Display results in dialog box
        JOptionPane.showMessageDialog(
                null,
                "===== Course Details =====\n\n"
                + "Module Code: " + moduleCode + "\n"
                + "Module Name: " + moduleName + "\n"
                + "Tuition Fees: UGX " + tuition,
                "VUPay Result",
                JOptionPane.INFORMATION_MESSAGE);
    }
}