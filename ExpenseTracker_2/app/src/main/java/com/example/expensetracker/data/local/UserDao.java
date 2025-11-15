package com.example.expensetracker.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.expensetracker.data.model.User;

import java.util.List;

@Dao
public interface UserDao {

    @Insert
    void insert(User user);

    @Update
    void update(User user);

    @Query("SELECT * FROM user_table WHERE email = :email AND password = :password LIMIT 1")
    User loginUser(String email, String password);

    @Query("SELECT * FROM user_table WHERE email = :email LIMIT 1")
    User getUserByEmail(String email);

    @Query("SELECT * FROM user_table")
    LiveData<List<User>> getAllUsers();

    @Query("UPDATE user_table SET isLoggedIn = :status WHERE email = :email")
    void setLoginStatus(String email, boolean status);

    @Query("UPDATE user_table SET password = :newPassword WHERE email = :email")
    void updatePassword(String email, String newPassword);


    @Query("SELECT * FROM user_table WHERE isLoggedIn = 1 LIMIT 1")
    LiveData<User> getLoggedInUser();

}
