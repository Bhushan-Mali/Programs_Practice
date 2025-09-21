package UtilClasses;

import java.util.Random;

public class GenerateRandomNumber {

    private static final int BANK_CODE = 8521;

    public static void main(String[] args) {

        Random random = new Random();
        StringBuilder accountNumber = new StringBuilder();

        for (int i = 0; i <= 3; i++) {
            int digit = random.nextInt(10);
            accountNumber.append(digit);
        }
        //System.out.println("Account number :: "+ GenerateRandomNumber.BANK_CODE+accountNumber);
        System.out.println("Account number :: "+ accountNumber);
    }
}
