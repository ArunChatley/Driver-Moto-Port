package com.arvs.ebikes.drivermotoport;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.Toast;

import com.arvs.ebikes.drivermotoport.navdrawer.NavdrawerActivity;
import com.arvs.ebikes.drivermotoport.registration.RegistrationActivity;
import com.arvs.ebikes.drivermotoport.unique_id.UniqueIdActivity;

public class SessionManager {

    // Shared Preferences
    SharedPreferences pref;

    // Editor for Shared preferences
    SharedPreferences.Editor editor;

    // Context
    Context _context;

    // Shared pref mode
    int PRIVATE_MODE = 0;

    // Sharedpref file name
    private static final String PREF_NAME = "LoginPref";
    // User name (make variable public to access from outside)
    public static final String KEY_PHONE = "phone";
    private static final String IS_LOGIN = "IsLoggedIn";



    // Constructor
    public SessionManager(Context context){
        this._context = context;
        pref = _context.getSharedPreferences(PREF_NAME, PRIVATE_MODE);
        editor = pref.edit();
    }



    /**
     * Create login session
     * */
    public void createLoginSession(String phone){
        // Storing login value as TRUE
        editor.putBoolean(IS_LOGIN, true);

        // Storing name in pref
        editor.putString(KEY_PHONE, phone);



        // commit changes
        editor.commit();
    }

    /**
     * Check login method wil check user login status
     * If false it will redirect user to login page
     * Else won't do anything
     * */
    public void checkLogin(){
        // Check login status
        Toast.makeText(_context, "Status"+this.isLoggedIn(), Toast.LENGTH_SHORT).show();
        if(!this.isLoggedIn()){
            // user is not logged in redirect him to Login Activity
            Intent i = new Intent(_context, RegistrationActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

            // Add new Flag to start new Activity
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            _context.startActivity(i);
            //Intent i = new Intent(_context, UniqueIdActivity.class);
            // Closing all the Activities
            //i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

            // Add new Flag to start new Activity
            //  i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

            // Staring Login Activity


        }
        else {
            _context.startActivity(new Intent(_context, NavdrawerActivity.class));
        }

    }
    public boolean isLoggedIn(){
        return pref.getBoolean(IS_LOGIN, false);
    }
}
