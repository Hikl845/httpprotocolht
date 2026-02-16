package org.example;

import java.util.Scanner;

public class jHttpImageStatusCli {

    public void askStatus() {
        Scanner scanner = new Scanner(System.in);
        HttpStatusImageDownloader loader = new HttpStatusImageDownloader();

        System.out.println("Enter HTTP status code:");

        String input = scanner.nextLine();

        int code;

        try {
            code = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Please enter valid number");
            return;
        }

        try {
            loader.downloadStatusImage(code);
        } catch (Exception e) {
            System.out.println("There is not image for HTTP status " + code);
        }
    }
}
