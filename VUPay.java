package com.mycompany.vupay;

import java.util.Scanner;

public class VUPay {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ModuleCode (BSF/BIT/BCS/BCE): ");
        String moduleCode = sc.nextLine().trim().toUpperCase();

        String moduleName;
        int tuition;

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
                System.out.println("Wrong Module Code details");
                sc.close();
                return;
        }

        System.out.println("Module: " + moduleName);
        System.out.println("ModuleCode: " + moduleCode);
        System.out.println("Tuition: " + tuition);

        sc.close();
    }
}