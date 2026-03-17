package com.wallet.service;

import com.wallet.dao.ExpenseDAO;
import com.wallet.model.Expense;

import java.util.List;

public class AnalyticsService {

    ExpenseDAO dao = new ExpenseDAO();

    public void showTotalExpenses(int userId){

        List<Expense> list = dao.getExpenses(userId);

        double total = 0;

        for(Expense e : list){
            total += e.getAmount();
        }

        System.out.println("Total Expenses : " + total);
    }
}