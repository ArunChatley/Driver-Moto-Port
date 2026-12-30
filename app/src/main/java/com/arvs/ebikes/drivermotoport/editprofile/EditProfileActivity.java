package com.arvs.ebikes.drivermotoport.editprofile;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.preference.PreferenceManager;
import android.provider.MediaStore;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.util.Patterns;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.arvs.ebikes.drivermotoport.Api;
import com.arvs.ebikes.drivermotoport.R;
import com.basgeekball.awesomevalidation.AwesomeValidation;
import com.basgeekball.awesomevalidation.ValidationStyle;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static android.provider.MediaStore.Files.FileColumns.MEDIA_TYPE_IMAGE;


public class EditProfileActivity extends AppCompatActivity {
    // Activity request codes

    private ImageView profile_imageView;
    private Toolbar toolbar;
    private RequestQueue mRequestQueue;
    private AwesomeValidation awesomeValidation;
    private EditText ed_profile_first_name, ed_profile_last_name, ed_profile_email;
    private  TextView ed_reg_phone_no;
     String first_name,last_name, email,phone;
    private Button btn_profile_update;
    Bitmap bmp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);
        toolbar = findViewById(R.id.toolbar_edit_profile);

        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Edit Profile");
        mRequestQueue = Volley.newRequestQueue(EditProfileActivity.this);
        ed_profile_first_name = findViewById(R.id.ed_profile_first_name);
        ed_profile_last_name = findViewById(R.id.ed_profile_last_name);
        ed_profile_email = findViewById(R.id.ed_profile_email);
        ed_reg_phone_no = findViewById(R.id.ed_reg_phone_no);
        btn_profile_update=findViewById(R.id.btn_profile_update);
        profile_imageView=findViewById(R.id.profile_imageView);
        first_name = ed_profile_first_name.getText().toString();
        last_name = ed_profile_last_name.getText().toString();
        phone = ed_reg_phone_no.getText().toString();
        email = ed_profile_email.getText().toString();

        awesomeValidation = new AwesomeValidation(ValidationStyle.BASIC);
        mRequestQueue= Volley.newRequestQueue(EditProfileActivity.this);
       // getDriverData();
        profile_imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(i,101);
       }
        });
        btn_profile_update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveDriverData();
            }
        });

//        first_name=ed_profile_first_name.getText().toString();
//        last_name=ed_profile_last_name.getText().toString();
//        email=ed_profile_email.getText().toString();
//        phone=ed_reg_phone_no.getText().toString();

 }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {
            case android.R.id.home:
                onBackPressed();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    public void getDriverData() {

        StringRequest stringRequest = new StringRequest(Request.Method.GET,Api.GET_DRIVER_PROFIE, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Toast.makeText(EditProfileActivity.this, "DATA" + response, Toast.LENGTH_SHORT).show();

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                Toast.makeText(EditProfileActivity.this, "Error" + error, Toast.LENGTH_SHORT).show();
            }
        });
        mRequestQueue.add(stringRequest);
    }

    public void saveDriverData() {

        awesomeValidation.addValidation(EditProfileActivity.this, R.id.ed_profile_first_name, "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}$", R.string.nameerror);
        awesomeValidation.addValidation(EditProfileActivity.this, R.id.ed_profile_last_name, "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}$", R.string.nameerror);
        //awesomeValidation.addValidation(EditProfileActivity.this, R.id.ed_reg_phone_no, "^[2-9]{2}[0-9]{8}$", R.string.mobileerror);
        awesomeValidation.addValidation(EditProfileActivity.this, R.id.ed_profile_email, Patterns.EMAIL_ADDRESS, R.string.emailerror);
        if(awesomeValidation.validate()) {

         StringRequest stringRequest = new StringRequest(Request.Method.POST, Api.DRIVER_PROFILE_UPDATE, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Toast.makeText(EditProfileActivity.this, "DATA" + response, Toast.LENGTH_SHORT).show();

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                Toast.makeText(EditProfileActivity.this, "Error" + error, Toast.LENGTH_SHORT).show();
            }
        }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();

                params.put("first_name", first_name);
                params.put("last_name", last_name);
                params.put("mobile", phone);
                params.put("email", email);
                return params;
            }
        };
        mRequestQueue.add(stringRequest);
    }
  }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if(data!=null){
            Bundle b = data.getExtras();
            bmp = (Bitmap) b.get("data");
            profile_imageView.setImageBitmap(bmp);
        }
        else{
            Toast.makeText(this, "Try Again", Toast.LENGTH_SHORT).show();
        }

        super.onActivityResult(requestCode, resultCode, data);
    }
}
