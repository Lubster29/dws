package com.wallet.util;

import com.wallet.dao.ExpenseDAO;
import com.wallet.model.Expense;

import java.util.List;

public class ReportGenerator {

    ExpenseDAO dao = new ExpenseDAO();

    public void generateReport(int userId){

        List<Expense> list = dao.getExpenses(userId);

        System.out.println("------ Expense Report ------");

        for(Expense e : list){

            System.out.println(
                    e.getExpenseId()+" | "+
                    e.getCategory()+" | "+
                    e.getAmount()+" | "+
                    e.getExpenseDate()
            );
        }
    }
}