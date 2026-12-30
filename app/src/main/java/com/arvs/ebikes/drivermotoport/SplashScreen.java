package com.arvs.ebikes.drivermotoport;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;

import com.arvs.ebikes.drivermotoport.navdrawer.NavdrawerActivity;
import com.arvs.ebikes.drivermotoport.registration.RegistrationActivity;

public class SplashScreen extends AppCompatActivity {

    // Splash screen timer
    private static int SPLASH_TIME_OUT = 3000;
    SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);
        session = new SessionManager(getApplicationContext());
        new Handler().postDelayed(new Runnable() {

            //

            //* Showing splash screen with a timer. This will be useful when you

            //* want to show case your app logo / company

            //

            @Override
            public void run() {
                // This method will be executed once the timer is over
                // Start your app main activity

//                startActivity(new Intent(SplashScreen.this,RegistrationActivity.class));
                session.checkLogin();
                // close this activity
                finish();
            }
        }, SPLASH_TIME_OUT);
    }
}
