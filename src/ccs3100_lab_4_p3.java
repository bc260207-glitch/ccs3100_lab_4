import java.util.Scanner;

public class ccs3100_lab_4_p3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // input
        System.out.print("Enter Code (MCS/ME/MPM/MEOH): ");
        String code = input.next().toUpperCase();
        //code = code.toUpperCase();
        System.out.print("Enter Semester No: ");
        int semesterNum = input.nextInt();
        System.out.print("Enter Credit Hours Registered: ");
        int creditHour = input.nextInt();

        // matching
        String programName = "";
        int semeterFee = 0;
        int feePerCredit = 0;
        if (code.equals("MCS")) {
            programName = "Master of Computer Science";
            feePerCredit = 250;
            switch(semesterNum) {
            case 1: semeterFee = 1250;
            break;
            case 2: semeterFee = 1000;
            break;
            }
        } else if (code.equals("ME")) {
            programName = "Master of Environment";
            feePerCredit = 250;
            switch(semesterNum) {
            case 1: semeterFee = 1400;
            break;
            case 2: semeterFee = 1100;
            break;
            }
        } else if (code.equals("MPM")) {
            programName = "Master in Plantation Management";
            feePerCredit = 275;
            switch(semesterNum) {
            case 1: semeterFee = 1250;
            break;
            case 2: semeterFee = 1000;
            break;
            }
        } else if (code.equals("MEOH")) {
            programName = "Master of Environmental and Occupational Health";
            feePerCredit = 350;
            switch(semesterNum) {
            case 1: semeterFee = 1250;
            break;
            case 2: semeterFee = 1000;
            break;
            }
        }

        //System.out.printf("check data", semeterFee);
        //System.out.printf("check data", creditHour);
        //System.out.printf("check data", feePerCredit);
        int totalFee = semeterFee + (creditHour * feePerCredit);

        // output
        System.out.print("\n--------------------------------------------------------------");
        System.out.printf("\nMaster Program: %s", programName);
        System.out.printf("\nSemester No: %d", semesterNum);
        System.out.printf("\nCredit Hours: %d", creditHour);
        System.out.printf("\nMCTotal Tuition Fees: RM %d", totalFee);
    }
}