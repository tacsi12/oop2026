package oop.labor02;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // bank
//        BankAccount account1 = new BankAccount("OTP00001");
//        System.out.println(account1.getAccountNumber()+": "+account1.getBalance());
//        account1.deposit(1000);
//        boolean result = account1.withdraw(500);
//        if ( !result ){
//            System.out.println("You do not have sufficient funds for this operation!");
//        }
//        System.out.println(account1.getAccountNumber()+": "+account1.getBalance());
//        account1.withdraw(1000);
//        BankAccount account2 = new BankAccount("OTP00002");
//        System.out.println(account2.getAccountNumber()+": "+account2.getBalance());
//        account2.deposit(2000);
//        System.out.println(account2.getAccountNumber()+": "+account2.getBalance());

        //rect

//        Rectangle[] rectangles = new Rectangle[ 10 ];
//        Random rand = new Random();
//
//        double total_area = 0.0;
//
//        for(int i = 0; i < rectangles.length; i++) {
//            double length = 1 + rand.nextInt(10);
//            double width = 1 + rand.nextInt(10);
//            rectangles[i] = new Rectangle(length, width);
//            System.out.println(rectangles[i].getLength() + " " + rectangles[i].getWidth() + " " + rectangles[i].perimiter() + " " + rectangles[i].area());
//            total_area += rectangles[i].area();
//        }
//        System.out.println("total area : " + total_area);
        System.out.println(DateUtil.isValidDate(2000,2, 29) == true);
        System.out.println(DateUtil.isValidDate(2000,2, 30) == false);
        System.out.println(DateUtil.isValidDate(1900,2, 29) == false);
        System.out.println(DateUtil.isValidDate(1900,2, 28) == true);
        System.out.println(DateUtil.isValidDate(-1900,2, 28) == false);
        System.out.println(DateUtil.isValidDate(0,2, 28) == false);
        System.out.println(DateUtil.isValidDate(2021,2, 29) == false);
        System.out.println(DateUtil.isValidDate(2020,2, 29) == true);
        System.out.println(DateUtil.isValidDate(2020,1, 32) == false);
        System.out.println(DateUtil.isValidDate(2020,1, 0) == false);
        System.out.println(DateUtil.isValidDate(2020,0, 0) == false);
        System.out.println(DateUtil.isValidDate(2020,4, 31) == false);
        System.out.println(DateUtil.isValidDate(2020,1, 31) == true);

    }
}
