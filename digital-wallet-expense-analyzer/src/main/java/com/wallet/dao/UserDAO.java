package com.wallet.dao;

import com.wallet.config.DBConnection;
import com.wallet.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public boolean registerUser(User user) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO users(name,email,password) VALUES(?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());

            ps.executeUpdate();

            return true;

        } catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }

    public int login(String email,String password){

        try{

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT user_id FROM users WHERE email=? AND password=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1,email);
            ps.setString(2,password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return rs.getInt("user_id");
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return -1;
    }
}