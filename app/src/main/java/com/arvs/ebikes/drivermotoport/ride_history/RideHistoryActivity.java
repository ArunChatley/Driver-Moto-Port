package com.arvs.ebikes.drivermotoport.ride_history;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.arvs.ebikes.drivermotoport.Api;
import com.arvs.ebikes.drivermotoport.R;

public class RideHistoryActivity extends AppCompatActivity {
    private RecyclerView ridehistory_rv;
    private Toolbar toolbar;
    private RideHistoryAdapter adapter;
    private RequestQueue mRequestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ride_history);
        toolbar = findViewById(R.id.toolbar_ride_history);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Ride History");
        ridehistory_rv=findViewById(R.id.ridehistory_rv);

        mRequestQueue= Volley.newRequestQueue(RideHistoryActivity.this);

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        ridehistory_rv.setLayoutManager(layoutManager);
        adapter = new RideHistoryAdapter();
        ridehistory_rv.setAdapter(adapter);
        getHistoryData();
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


    public void getHistoryData(){
        StringRequest stringRequest=new StringRequest(Request.Method.GET, Api.USER_BOOK_RIDE_HISTORY, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                Toast.makeText(RideHistoryActivity.this, "Response"+response, Toast.LENGTH_SHORT).show();

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(RideHistoryActivity.this, "Error"+error, Toast.LENGTH_SHORT).show();
            }
        });
        mRequestQueue.add(stringRequest);


    }
}
