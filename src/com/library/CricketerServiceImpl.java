
package com.library;

import com.cricketer.Cricket;

public class CricketerServiceImpl implements CricketerService {

    Cricket[] cricket = new Cricket[2];
    int count = 0;

    @Override
    public void createCricketer(Cricket cricket) {

        if (count < this.cricket.length) {
            this.cricket[count] = cricket;
            count++;

            System.out.println("Cricketer added successfully");

        } else {
            System.out.println("Sorry! Cricketer storage is full");
            return;
        }
    }

    @Override
    public void updateCricketer(int jersyNo, String CricketerName,
            String dob, double country, String style) {

        System.out.println("Request for updating cricketer!");

        for (int i = 0; i < count; i++) {

            if (jersyNo == cricket[i].getJersyNo()) {

                Cricket cric = cricket[i];

                cric.setCricketerName(CricketerName);
                cric.setDob(dob);
                cric.setCountry(country);
                cric.setStyle(style);

                System.out.println("Cricketer updated successfully");
                return;
            }
        }

        System.out.println("Cricketer not found");
    }

    @Override
    public void deleteCricketer(int jersyNo) {

        System.out.println("Request for deleting cricketer!");

        for (int i = 0; i < count; i++) {

            if (jersyNo == cricket[i].getJersyNo()) {

                for (int j = i; j < count - 1; j++) {
                    cricket[j] = cricket[j + 1];
                }

                cricket[count - 1] = null;
                count--;

                System.out.println("Cricketer deleted successfully");
                return;
            }
        }

        System.out.println("Cricketer not found");
    }

    @Override
    public void FindByJersyNo(int jersyNo) {

        System.out.println("===================================");

        System.out.println("Request for finding cricketer by jersey number");

        boolean flag = false;

        for (int i = 0; i < count; i++) {

            if (jersyNo == cricket[i].getJersyNo()) {

                cricket[i].displayCricketInfo();
                flag = true;
                break;
            }
        }

        if (!flag) {
            System.out.println("Cricketer not found. Please provide valid jersey number");
        }

        System.out.println("===================================");
    }

    @Override
    public void FindAllCricketers() {

        System.out.println("===================================");

        System.out.println("Displaying all cricketers");

        for (int i = 0; i < count; i++) {

            Cricket cric = cricket[i];
            cric.displayCricketInfo();
        }

        System.out.println("===================================");
    }
}
