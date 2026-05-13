import java.util.Scanner;

public class ccs3100_lab_4_p2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //standard
        System.out.print("\t-bmiNum information-\n"
        		+ "bmiNum (18.5-24.9)  Normal\n"
        		+ "bmiNum (25-29.9)  Over Weight\n"
        		+ "bmiNum (30-34.9)  Obese\n"
        		+ "bmiNum (>=35)     Severely Obese\n"
        		+ "\n\t-CAUTION!!-\n"
        		+ "Women – waist size > 35 inches\n"
        		+ "Men – waist size > 40 inches\n"
        		+ "----- HIGHER RISK FOR HEART DISEASE AND TYPE 2 DIABETES!!------\n");
        
        // input
        System.out.print("\nInput gender (M/F): ");
        char gender = input.next().charAt(0);
        gender = Character.toUpperCase(gender);
        System.out.print("Input bmiNum: ");
        double bmiNum = input.nextDouble();
        System.out.print("Enter waist size: ");
        double waistSize = input.nextDouble();

        // bmiType
        String bmiType = "";
        if (bmiNum >= 18.5 && bmiNum <= 24.9) {
        	bmiType = "Normal";
        } else if (bmiNum >= 25 && bmiNum <= 29.9) {
        	bmiType = "Overweight";
        } else if (bmiNum >= 30 && bmiNum <= 34.9) {
        	bmiType = "Obese";
        } else if (bmiNum >= 35) {
        	bmiType = "Severely Obese";
        }

        //output
        if ((gender == 'F' && waistSize > 35) || (gender == 'M' && waistSize > 40)) {
        	System.out.print("\nResult:\n");
        	System.out.printf("%s\n", bmiType);
        	System.out.print("----- HIGHER RISK FOR HEART DISEASE AND TYPE 2 DIABETES!!-----\n");
        }else{
        	System.out.print("\nResult:\n");
        	System.out.printf("%s\n", bmiType);
        	System.out.print("----- NO RISK FOR HEART DISEASE AND TYPE 2 DIABETES!!-----\n");
        }
    }
}