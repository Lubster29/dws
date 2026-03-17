package com.wallet.main;

import com.wallet.dao.UserDAO;
import com.wallet.service.AnalyticsService;
import com.wallet.service.WalletService;
import com.wallet.util.ReportGenerator;
import com.wallet.model.User;

import java.util.Scanner;

public class WalletApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        WalletService wallet = new WalletService();
        AnalyticsService analytics = new AnalyticsService();
        ReportGenerator report = new ReportGenerator();

        int userId = -1;

        while(true){

            System.out.println("\n1 Register");
            System.out.println("2 Login");
            System.out.println("3 Add Expense");
            System.out.println("4 View Total Expense");
            System.out.println("5 View Report");
            System.out.println("6 Exit");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    sc.nextLine();
                    System.out.println("Name:");
                    String name = sc.nextLine();

                    System.out.println("Email:");
                    String email = sc.nextLine();

                    System.out.println("Password:");
                    String pass = sc.nextLine();

                    userDAO.registerUser(new User(name,email,pass));
                    break;

                case 2:
                    sc.nextLine();
                    System.out.println("Email:");
                    email = sc.nextLine();

                    System.out.println("Password:");
                    pass = sc.nextLine();

                    userId = userDAO.login(email,pass);

                    if(userId != -1)
                        System.out.println("Login Success");
                    else
                        System.out.println("Invalid Credentials");

                    break;

                case 3:
                    System.out.println("Amount:");
                    double amt = sc.nextDouble();

                    sc.nextLine();
                    System.out.println("Category:");
                    String cat = sc.nextLine();

                    System.out.println("Description:");
                    String desc = sc.nextLine();

                    wallet.addExpense(userId,amt,cat,desc);
                    break;

                case 4:
                    analytics.showTotalExpenses(userId);
                    break;

                case 5:
                    report.generateReport(userId);
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}