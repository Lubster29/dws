package com.wallet.dao;

import com.wallet.config.DBConnection;
import com.wallet.model.Expense;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {

    public void addExpense(Expense expense) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO expenses(user_id,amount,category,description,expense_date) VALUES(?,?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, expense.getUserId());
            ps.setDouble(2, expense.getAmount());
            ps.setString(3, expense.getCategory());
            ps.setString(4, expense.getDescription());
            ps.setDate(5, expense.getExpenseDate());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Expense> getExpenses(int userId) {

        List<Expense> list = new ArrayList<>();

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM expenses WHERE user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Expense e = new Expense();

                e.setExpenseId(rs.getInt("expense_id"));
                e.setUserId(rs.getInt("user_id"));
                e.setAmount(rs.getDouble("amount"));
                e.setCategory(rs.getString("category"));
                e.setDescription(rs.getString("description"));
                e.setExpenseDate(rs.getDate("expense_date"));

                list.add(e);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }
}