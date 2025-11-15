package com.example.expensetracker.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.expensetracker.data.local.UserDao;
import com.example.expensetracker.data.model.User;
import com.example.expensetracker.data.ExpenseDatabase;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UserRepository {

    private UserDao userDao;
    private LiveData<List<User>> allUsers;
    private ExecutorService executor;

    public UserRepository(Application application) {
        ExpenseDatabase db = ExpenseDatabase.getInstance(application);
        userDao = db.userDao();
        allUsers = userDao.getAllUsers();
        executor = Executors.newSingleThreadExecutor();
    }

    public void insert(User user) {
        executor.execute(() -> userDao.insert(user));
    }

    public void update(User user) {
        executor.execute(() -> userDao.update(user));
    }

    public void updatePassword(String email, String newPassword) {
        executor.execute(() -> userDao.updatePassword(email, newPassword));
    }

    public User loginUser(String email, String password) {
        return userDao.loginUser(email, password);
    }

    public User getUserByEmail(String email) {
        return userDao.getUserByEmail(email);
    }

    public void setLoginStatus(String email, boolean status) {
        executor.execute(() -> userDao.setLoginStatus(email, status));
    }

    public LiveData<List<User>> getAllUsers() {
        return allUsers;
    }

    // ✅ New method to get the currently logged-in user
    public LiveData<User> getCurrentUser() {
        MutableLiveData<User> currentUser = new MutableLiveData<>();

        executor.execute(() -> {
            List<User> users = allUsers.getValue();
            if (users != null) {
                for (User u : users) {
                    if (u.isLoggedIn) {
                        currentUser.postValue(u);
                        return;
                    }
                }
            }
            currentUser.postValue(null);
        });

        return currentUser;
    }

    public LiveData<User> getLoggedInUser() {
        return userDao.getLoggedInUser(); // Query with WHERE isLoggedIn = 1
    }

}
