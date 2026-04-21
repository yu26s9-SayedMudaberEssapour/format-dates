package com.pluralsight;

import java.time.*;
import java.time.format.DateTimeFormatter;

import java.util.Date;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
//        Scanner scanner = new Scanner(System.in);
//
//
//        System.out.println("Please Enter the Current Date: ");
//        String curDate = scanner.nextLine();
//
//
//        System.out.println("Please Enter the Current Time: ");
//        String curTime = scanner.nextLine();


        /*
        04/22/2026
        2026-04-22
        Wednesday 22, 2026
        Wednesday, Apr 22, 2026 10:02 <- I have to display it like this
         */

        //This will get the current data

        ZonedDateTime gmtTime = ZonedDateTime.now(ZoneId.of("GMT"));
        DateTimeFormatter formatter;

        formatter = DateTimeFormatter.ofPattern("E, MMM dd, yyyy HH:mm");

        String formatterDate = gmtTime.format(formatter);

        System.out.println("Today in GMT time is: " + formatterDate);



        //Now I will be turning it into my own local time
        LocalTime time = LocalTime.now();
        DateTimeFormatter time1;
        time1 = DateTimeFormatter.ofPattern("HH:mm");
        String formatterTime = time.format(time1);


        LocalDate date = LocalDate.now();
        DateTimeFormatter date1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");

        String formattedDate = date.format(date1);

        System.out.println("Today in local time is: " + formatterTime + " on " + formattedDate);





    }
}
