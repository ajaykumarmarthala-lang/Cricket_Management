
package com.library;

import java.util.Scanner;
import com.cricketer.Cricket;

public class CricketerManagement {

    public static void main(String[] args) {

        System.out.println("Welcome to Cricketer Management Application!");

        Scanner scanner = new Scanner(System.in);

        CricketerService cricketerService = new CricketerServiceImpl();

        boolean flag = true;

        while (flag) {

            System.out.println("1. Create Cricketer");
            System.out.println("2. Update Cricketer");
            System.out.println("3. Delete Cricketer");
            System.out.println("4. Find By Jersey Number");
            System.out.println("5. Display All Cricketers");
            System.out.println("6. EXIT");

            System.out.println("Choose any service between (1-6)");

            int choice = scanner.nextInt();

            switch (choice) {

            case 1: {

                System.out.println("Enter jersey number");
                int jersyNo = scanner.nextInt();

                System.out.println("Enter cricketer name");
                scanner.nextLine();
                String name = scanner.nextLine();

                System.out.println("Enter date of birth");
                String dob = scanner.nextLine();

                System.out.println("Enter country");
                double country = scanner.nextDouble();

                System.out.println("Enter playing style");
                scanner.nextLine();
                String style = scanner.nextLine();

                Cricket cricket = new Cricket(
                        jersyNo, name, dob, country, style);

                cricketerService.createCricketer(cricket);

                break;
            }

            case 2: {

                System.out.println("Enter jersey number");
                int jersyNo = scanner.nextInt();

                System.out.println("Enter cricketer name");
                scanner.nextLine();
                String name = scanner.nextLine();

                System.out.println("Enter date of birth");
                String dob = scanner.nextLine();

                System.out.println("Enter country");
                double country = scanner.nextDouble();

                System.out.println("Enter playing style");
                scanner.nextLine();
                String style = scanner.nextLine();

                cricketerService.updateCricketer(
                        jersyNo, name, dob, country, style);

                break;
            }

            case 3: {

                System.out.println("Enter jersey number");
                int jersyNo = scanner.nextInt();

                cricketerService.deleteCricketer(jersyNo);

                break;
            }

            case 4: {

                System.out.println("Enter jersey number");
                int jersyNo = scanner.nextInt();

                cricketerService.FindByJersyNo(jersyNo);

                break;
            }

            case 5: {

                cricketerService.FindAllCricketers();

                break;
            }

            case 6: {

                System.out.println("Thanks for using our application. Visit again!");

                flag = false;

                break;
            }

            default:

                System.out.println("Invalid choice. Choose again!");

                break;
            }
        }

        scanner.close();
    }
}
