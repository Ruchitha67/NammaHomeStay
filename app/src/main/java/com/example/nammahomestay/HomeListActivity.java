package com.example.nammahomestay;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.nammahomestay.database.AppDatabase;
import com.example.nammahomestay.database.Homestay;

public class HomeListActivity extends AppCompatActivity {
    private AppDatabase db;
    private ImageButton btnUploadRoom, btnUploadToilet, btnUploadFarm;
    private CheckBox cbCleanliness, cbWater, cbParking, cbFood;
    private Button btnSaveProfile;
    private EditText etDailyMenu, etNearbyPlaces;

    private Uri roomImageUri, toiletImageUri, farmImageUri;
    private String currentType = "";

    private final ActivityResultLauncher<String> imagePickerLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    handleImagePick(uri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_list);

        db = AppDatabase.getInstance(this);

        btnUploadRoom = findViewById(R.id.btnUploadRoom);
        btnUploadToilet = findViewById(R.id.btnUploadToilet);
        btnUploadFarm = findViewById(R.id.btnUploadFarm);

        cbCleanliness = findViewById(R.id.cbCleanliness);
        cbWater = findViewById(R.id.cbWater);
        cbParking = findViewById(R.id.cbParking);
        cbFood = findViewById(R.id.cbFood);

        etDailyMenu = findViewById(R.id.etDailyMenu);
        etNearbyPlaces = findViewById(R.id.etNearbyPlaces);

        btnSaveProfile = findViewById(R.id.btnSaveProfile);

        btnUploadRoom.setOnClickListener(v -> {
            currentType = "Room";
            imagePickerLauncher.launch("image/*");
        });

        btnUploadToilet.setOnClickListener(v -> {
            currentType = "Toilet";
            imagePickerLauncher.launch("image/*");
        });

        btnUploadFarm.setOnClickListener(v -> {
            currentType = "Farm";
            imagePickerLauncher.launch("image/*");
        });

        btnSaveProfile.setOnClickListener(v -> {
            saveProfile();
        });
    }

    private void handleImagePick(Uri uri) {
        if (currentType.equals("Room")) {
            roomImageUri = uri;
            btnUploadRoom.setImageURI(uri);
        } else if (currentType.equals("Toilet")) {
            toiletImageUri = uri;
            btnUploadToilet.setImageURI(uri);
        } else if (currentType.equals("Farm")) {
            farmImageUri = uri;
            btnUploadFarm.setImageURI(uri);
        }

        Toast.makeText(this, currentType + " photo selected!", Toast.LENGTH_SHORT).show();
    }

    private void saveProfile() {
        String menu = etDailyMenu.getText().toString();
        String places = etNearbyPlaces.getText().toString();

        Homestay homestay = new Homestay();
        homestay.name = "Coorg Valley Stay";
        homestay.place = "Coorg";
        homestay.menu = menu;
        homestay.nearbyPlaces = places;
        homestay.price = 2500;

        db.homestayDao().insert(homestay);

        Toast.makeText(this, "Saved to Room Database", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(HomeListActivity.this, HomestaySelectionActivity.class);
        intent.putExtra("MENU", menu);
        intent.putExtra("PLACES", places);
        startActivity(intent);
    }
}