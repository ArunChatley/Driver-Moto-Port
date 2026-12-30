package com.arvs.ebikes.drivermotoport.navdrawer;

import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.design.widget.NavigationView;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBar;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.arvs.ebikes.drivermotoport.editprofile.EditProfileActivity;
import com.arvs.ebikes.drivermotoport.R;
import com.arvs.ebikes.drivermotoport.help.HelpActivity;
import com.arvs.ebikes.drivermotoport.notifications.NotificationActivity;
import com.arvs.ebikes.drivermotoport.ride_history.RideHistoryActivity;
import com.arvs.ebikes.drivermotoport.unique_id.UniqueIdActivity;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class NavdrawerActivity extends AppCompatActivity implements OnMapReadyCallback {
    private GoogleMap mMap;
    private GoogleApiClient mGoogleApiClient;
    private DrawerLayout mDrawerLayout;
    private Toolbar toolbar;
    private ActionBar actionbar;
    private ActionBarDrawerToggle actionBarDrawerToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_navdrawer);

        toolbar = findViewById(R.id.toolbar_botton_nav);
        setSupportActionBar(toolbar);
        mDrawerLayout = findViewById(R.id.drawer_layout);

        actionBarDrawerToggle = new ActionBarDrawerToggle(this, mDrawerLayout, toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        actionBarDrawerToggle.syncState();


        mDrawerLayout.addDrawerListener(
                new DrawerLayout.DrawerListener() {
                    @Override
                    public void onDrawerSlide(View drawerView, float slideOffset) {
                        // Respond when the drawer's position changes
                    }

                    @Override
                    public void onDrawerOpened(View drawerView) {
                        // Respond when the drawer is opened
                    }

                    @Override
                    public void onDrawerClosed(View drawerView) {
                        // Respond when the drawer is closed
                    }

                    @Override
                    public void onDrawerStateChanged(int newState) {
                        // Respond when the drawer motion state changes
                    }
                }
        );

        NavigationView navigationView = findViewById(R.id.nav_view);
        View headerView = navigationView.getHeaderView(0);
        TextView navheader_textview = headerView.findViewById(R.id.edit_profile);
        navheader_textview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(NavdrawerActivity.this, EditProfileActivity.class));
            }
        });

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

//                item.setChecked(true);
                switch (item.getItemId()) {
                    case R.id.nav_home:
                        Toast.makeText(NavdrawerActivity.this, "home Page", Toast.LENGTH_SHORT).show();
                        break;


                    case R.id.nav_History:
                        startActivity(new Intent(NavdrawerActivity.this, RideHistoryActivity.class));
                        break;
                    case R.id.nav_Notifications:

                        startActivity(new Intent(NavdrawerActivity.this, NotificationActivity.class));
                        break;

                    case R.id.nav_Help:
                        startActivity(new Intent(NavdrawerActivity.this, HelpActivity.class));
                        break;

                    case R.id.nav_Logout:
                        startActivity(new Intent(NavdrawerActivity.this, UniqueIdActivity.class));
                        break;
                }

                return true;
            }
        });

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

    }


    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Add a marker in Sydney and move the camera
        LatLng sydney = new LatLng(-34, 151);
        mMap.addMarker(new MarkerOptions().position(sydney).title("Marker in Sydney"));
        mMap.moveCamera(CameraUpdateFactory.newLatLng(sydney));


    }
    @Override
    public void onBackPressed() {
//        moveTaskToBack(true);
//        finish();
    }




}
