package com.example.pizzaapp.activities;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizzaapp.R;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;


public class OrderTrackingActivity extends AppCompatActivity implements OnMapReadyCallback {
    private GoogleMap mMap;
    private TextView tvEstimatedTime;
    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_tracking);
        this.tvStatus = (TextView) findViewById(R.id.tvStatus);
        this.tvEstimatedTime = (TextView) findViewById(R.id.tvEstimatedTime);
        this.tvStatus.setText("Order Preparing");
        this.tvEstimatedTime.setText("Estimated delivery time: 30 minutes");
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        this.mMap = googleMap;
        LatLng location = new LatLng(6.9271d, 79.8612d);
        this.mMap.addMarker(new MarkerOptions().position(location).title("Pizza Delivery").snippet("Your order is being prepared"));
        this.mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, 15.0f));
    }
}