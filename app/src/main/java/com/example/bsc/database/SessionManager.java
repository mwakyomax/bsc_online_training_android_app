package com.example.bsc.database;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "BSCSession";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_NAME = "name";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PHONE = "phone";
    private static final String KEY_ROLE = "role";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";
    
    private SharedPreferences pref;
    private SharedPreferences.Editor editor;
    private Context context;
    
    public SessionManager(Context context) {
        this.context = context;
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }
    
    public void createLoginSession(User user) {
        editor.putInt(KEY_USER_ID, user.getId());
        editor.putString(KEY_NAME, user.getName());
        editor.putString(KEY_EMAIL, user.getEmail());
        editor.putString(KEY_PHONE, user.getPhone());
        editor.putString(KEY_ROLE, user.getRole());
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.commit();
    }
    
    public User getLoggedInUser() {
        if (!isLoggedIn()) {
            return null;
        }
        
        User user = new User();
        user.setId(pref.getInt(KEY_USER_ID, -1));
        user.setName(pref.getString(KEY_NAME, null));
        user.setEmail(pref.getString(KEY_EMAIL, null));
        user.setPhone(pref.getString(KEY_PHONE, null));
        user.setRole(pref.getString(KEY_ROLE, User.ROLE_STUDENT));
        return user;
    }
    
    public boolean isLoggedIn() {
        return pref.getBoolean(KEY_IS_LOGGED_IN, false);
    }
    
    public boolean isAdmin() {
        return User.ROLE_ADMIN.equals(pref.getString(KEY_ROLE, ""));
    }
    
    public boolean isStudent() {
        return User.ROLE_STUDENT.equals(pref.getString(KEY_ROLE, ""));
    }
    
    public String getUserRole() {
        return pref.getString(KEY_ROLE, User.ROLE_STUDENT);
    }
    
    public String getUserEmail() {
        return pref.getString(KEY_EMAIL, null);
    }
    
    public String getUserName() {
        return pref.getString(KEY_NAME, null);
    }
    
    public void logout() {
        editor.clear();
        editor.commit();
    }
}
