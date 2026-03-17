package com.wallet.service;

import com.wallet.dao.ExpenseDAO;
import com.wallet.model.Expense;

import java.sql.Date;

public class WalletService {

    ExpenseDAO dao = new ExpenseDAO();

    public void addExpense(int userId,double amount,String category,String description){

        Expense e = new Expense(userId,amount,category,description,new Date(System.currentTimeMillis()));

        dao.addExpense(e);

        System.out.println("Expense Added Successfully");
    }
}