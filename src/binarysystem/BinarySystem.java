
package binarysystem;

import java.util.Scanner;

public class BinarySystem {

    
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);

        System.out.println("\n==========================================");
        System.out.println("|              Binary System             |");
        System.out.println("==========================================\n");
        
        System.out.print("Enter a Decimal number : ");
        int decimal = in.nextInt();
        
        String hex = Integer.toHexString(decimal).toUpperCase();
        String octal = Integer.toOctalString(decimal);
        String binary = Integer.toBinaryString(decimal);
        
        System.out.println("\n=========================================================================");
        System.out.println("|                    NUMBER SYSTEM CONVERSION TABLE                     |");
        System.out.println("=========================================================================");
        System.out.printf("| %-15s | %-15s | %-15s | %-15s | \n", "Decimal", "Binary", "Octal", "Hexadecimal");
        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("| %-15s | %-15s | %-15s | %-15s | \n", decimal, binary, octal, hex);
        System.out.println("=========================================================================");
        

    }
    
}
    