package com.arvs.ebikes.drivermotoport.registration;

import android.content.Intent;
import android.support.v7.app.ActionBar;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.arvs.ebikes.drivermotoport.APIUrl;
import com.arvs.ebikes.drivermotoport.Api;
import com.arvs.ebikes.drivermotoport.R;
import com.arvs.ebikes.drivermotoport.SessionManager;
import com.arvs.ebikes.drivermotoport.navdrawer.NavdrawerActivity;
import com.arvs.ebikes.drivermotoport.unique_id.UniqueIdActivity;
import com.basgeekball.awesomevalidation.AwesomeValidation;
import com.basgeekball.awesomevalidation.ValidationStyle;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class RegistrationActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private ActionBar actionbar;
    private ActionBarDrawerToggle actionBarDrawerToggle;
    private Button btn_reg_submit;
    private AwesomeValidation awesomeValidation;
    private EditText ed_driver_first_name,ed_driver_last_name,ed_driver_phone,ed_driver_email;
    private String first_name,last_name, email, phone;
    private TextView btn_login;
    private ProgressBar progBar;

//    String url= APIUrl.url+"Driver_registration_api";

    private RequestQueue mRequestQueue;
    SessionManager session;
//    SharedPreferences pref = getApplicationContext().getSharedPreferences("MyPref", 0); // 0 - for private mode
//    Editor editor = pref.edit();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);
        btn_reg_submit = findViewById(R.id.btn_reg_submit);
        ed_driver_first_name=findViewById(R.id.ed_driver_first_name);
        ed_driver_last_name=findViewById(R.id.ed_driver_last_name);
        ed_driver_phone=findViewById(R.id.ed_driver_phone);
        ed_driver_email=findViewById(R.id.ed_driver_email);
        btn_login=findViewById(R.id.btn_login);
        progBar=findViewById(R.id.progBar);

        toolbar = findViewById(R.id.toolbar_reg);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(false);
        getSupportActionBar().setTitle("Registration");
        awesomeValidation = new AwesomeValidation(ValidationStyle.BASIC);

        mRequestQueue= Volley.newRequestQueue(RegistrationActivity.this);
        session = new SessionManager(getApplicationContext());

        btn_reg_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                savedata();
            }
        });
        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               startActivity(new Intent(RegistrationActivity.this,UniqueIdActivity.class));
            }
        });
    }

    private void savedata() {

        first_name = ed_driver_first_name.getText().toString();
        last_name = ed_driver_last_name.getText().toString();
        phone = ed_driver_phone.getText().toString();
        email = ed_driver_email.getText().toString();
        awesomeValidation.addValidation(RegistrationActivity.this, R.id.ed_driver_first_name, "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}$", R.string.nameerror);
        awesomeValidation.addValidation(RegistrationActivity.this, R.id.ed_driver_last_name, "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}$", R.string.nameerror);
        awesomeValidation.addValidation(RegistrationActivity.this, R.id.ed_driver_phone, "^[2-9]{2}[0-9]{8}$", R.string.mobileerror);
        awesomeValidation.addValidation(RegistrationActivity.this, R.id.ed_driver_email, Patterns.EMAIL_ADDRESS, R.string.emailerror);
      if (awesomeValidation.validate()) {
          progBar.setVisibility(View.VISIBLE);

            StringRequest stringRequest=new StringRequest(Request.Method.POST, Api.DRIVER_REGISTRATION , new Response.Listener<String>() {
                @Override
                public void onResponse(String response){

                    try
                    {
                        //Toast.makeText(RegistrationActivity.this, response, Toast.LENGTH_SHORT).show();
                        JSONObject jsonObject= new JSONObject(response);
                        String status=jsonObject.getString("status");
                       // Toast.makeText(RegistrationActivity.this, "Status"+status, Toast.LENGTH_SHORT).show();
                        String msg=jsonObject.getString("msg");
                        if(TextUtils.equals(status,"1")){
                            session.createLoginSession(phone);
                            progBar.setVisibility(View.GONE);
                            Toast.makeText(RegistrationActivity.this, msg, Toast.LENGTH_SHORT).show();

                            startActivity(new Intent(RegistrationActivity.this, NavdrawerActivity.class));
                        }
                        else {
                               Toast.makeText(RegistrationActivity.this, msg, Toast.LENGTH_SHORT).show();
                             }

                    }catch(Exception ex){
                        progBar.setVisibility(View.GONE);
                    }

                }
            }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    Toast.makeText(RegistrationActivity.this, "Please try again"+error, Toast.LENGTH_SHORT).show();
                    progBar.setVisibility(View.GONE);
                }
            }){
                @Override
                protected Map<String,String> getParams() throws AuthFailureError {
                  Map<String, String> params = new HashMap<String, String>();

                    params.put("first_name",first_name);
                    params.put("last_name",last_name);
                    params.put("mobile", phone);
                    params.put("email", email);
                    return params;
                }
      };

            mRequestQueue.add(stringRequest);
//            ed_driver_name.setText("");
//            ed_driver_phone.setText("");
//            ed_driver_email.setText("");
            }
    }



    @Override
    public void onBackPressed() {
        moveTaskToBack(true);
        finish();
    }
}


