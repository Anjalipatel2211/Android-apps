package com.example.expensetracker.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.expensetracker.data.model.User;
import com.example.expensetracker.repository.UserRepository;
import java.util.List;

public class UserViewModel extends AndroidViewModel {

    private UserRepository repository;
    private LiveData<List<User>> allUsers;

    public UserViewModel(@NonNull Application application) {
        super(application);
        repository = new UserRepository(application);
        allUsers = repository.getAllUsers();
    }

    // Insert new user
    public void insert(User user) {
        repository.insert(user);
    }

    // Update existing user
    public void update(User user) {
        repository.update(user);
    }

    // Fetch all users
    public LiveData<List<User>> getAllUsers() {
        return allUsers;
    }

    // Login user
    public User loginUser(String email, String password) {
        return repository.loginUser(email, password);
    }

    // Get user by email
    public User getUserByEmail(String email) {
        return repository.getUserByEmail(email);
    }

    // Update password
    public void updatePassword(String email, String newPassword) {
        repository.updatePassword(email, newPassword);
    }

    // Set login status (email + boolean)
    public void setLoginStatus(String email, boolean status) {
        repository.setLoginStatus(email, status);
    }

    public LiveData<User> getCurrentUser() {
        return repository.getLoggedInUser();
    }


}
