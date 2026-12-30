package com.arvs.ebikes.drivermotoport.unique_id;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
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
import com.arvs.ebikes.drivermotoport.registration.RegistrationActivity;
import com.basgeekball.awesomevalidation.AwesomeValidation;
import com.basgeekball.awesomevalidation.ValidationStyle;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class UniqueIdActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private Button btn_uniqueId_submit;
    private AwesomeValidation awesomeValidation;
    private EditText ed_mobile_number,ed_unique_id;
    private String driver_unique_id, phone;
    String url= APIUrl.url+"Driver_verification_api";
    private RequestQueue mRequestQueue;
    SessionManager session;

//    http://pragyaonlinemarketing.com/bike/api/index.php/
//    Parameter:
//    mobile,driver_unique_id



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_unique_id);

        btn_uniqueId_submit=findViewById(R.id.btn_uniqueId_submit);
        ed_mobile_number=findViewById(R.id.ed_mobile_number);
        ed_unique_id=findViewById(R.id.ed_unique_id);

        toolbar = findViewById(R.id.toolbar_unique_id);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(false);
        getSupportActionBar().setTitle("Unique Id");
        awesomeValidation = new AwesomeValidation(ValidationStyle.BASIC);

        setSupportActionBar(toolbar);
        mRequestQueue= Volley.newRequestQueue(UniqueIdActivity.this);
        session = new SessionManager(getApplicationContext());
        btn_uniqueId_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                savedata();

            }
        });
    }

    private void savedata(){

        driver_unique_id = ed_unique_id.getText().toString();
        phone = ed_mobile_number.getText().toString();

        awesomeValidation.addValidation(UniqueIdActivity.this, R.id.ed_unique_id, "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}$", R.string.unique_id_error);
        awesomeValidation.addValidation(UniqueIdActivity.this, R.id.ed_mobile_number, "^[2-9]{2}[0-9]{8}$", R.string.mobileerror);



        if (awesomeValidation.validate()) {
            StringRequest stringRequest=new StringRequest(Request.Method.POST, Api.DRIVER_VERIFICATION, new Response.Listener<String>() {
                @Override
                public void onResponse(String response) {


                    try {
                        JSONObject jsonObject  = new JSONObject(response);
                        String status=jsonObject.getString("status");
                        // Toast.makeText(RegistrationActivity.this, "Status"+status, Toast.LENGTH_SHORT).show();
                        String msg=jsonObject.getString("msg");
                  if(TextUtils.equals(status,"1")) {
                            session.createLoginSession(phone);
                            Toast.makeText(UniqueIdActivity.this, msg, Toast.LENGTH_SHORT).show();
                           startActivity(new Intent(UniqueIdActivity.this, NavdrawerActivity.class));
                        }
                        else{
                            Toast.makeText(UniqueIdActivity.this, msg, Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }



                }
            }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {

                    Toast.makeText(UniqueIdActivity.this, "Error"+error, Toast.LENGTH_SHORT).show();

                }
            }){
                @Override
                protected Map<String,String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<String, String>();
//                    "driver_unique_id": "1001",
//                            "first_name": "rohit",
//                            "last_name": "verma1",
//                            "mobile": "9958704097",
                    params.put("mobile","9958704097");
                    params.put("driver_unique_id","1001");

                    return params;
                }
            };

            mRequestQueue.add(stringRequest);
        }

    }


//    @Override
//    public void onBackPressed() {
//       moveTaskToBack(true);
//        finish();
//    }
}
