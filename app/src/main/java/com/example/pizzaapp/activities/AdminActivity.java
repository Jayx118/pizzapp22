package com.example.pizzaapp.activities;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.InputType;
import android.view.View;
import android.widget.*;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.example.pizzaapp.R;

import java.io.IOException;

public class AdminActivity extends AppCompatActivity {

    private static final int REQUEST_GALLERY = 100;
    private static final int REQUEST_CAMERA = 101;

    private ImageView ivPizzaImage;
    private Spinner spinnerCategory;
    private LinearLayout ingredientsLayout;

    private Uri selectedImageUri;
    private Bitmap capturedImageBitmap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        ivPizzaImage = findViewById(R.id.ivPizzaImage);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        ingredientsLayout = findViewById(R.id.ingredientsLayout);

        // Load categories into spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.pizza_categories,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);


        findViewById(R.id.btnSelectPhoto).setOnClickListener(v -> openGallery());

        findViewById(R.id.btnTakePhoto).setOnClickListener(v -> openCamera());

        findViewById(R.id.btnAddIngredient).setOnClickListener(v -> addIngredientField());

        // Save pizza
        findViewById(R.id.btnSavePizza).setOnClickListener(v -> savePizza());
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, REQUEST_GALLERY);
    }

    private void openCamera() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA);
        } else {
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(intent, REQUEST_CAMERA);
        }
    }

    private void addIngredientField() {
        EditText editText = new EditText(this);
        editText.setHint("Ingredient");
        editText.setInputType(InputType.TYPE_CLASS_TEXT);
        ingredientsLayout.addView(editText);
    }

    private void savePizza() {
        EditText etName = findViewById(R.id.etPizzaName);
        EditText etDesc = findViewById(R.id.etDescription);
        EditText etPrice = findViewById(R.id.etPrice);
        RadioGroup rgSize = findViewById(R.id.rgSize);
        RadioGroup rgCrust = findViewById(R.id.rgCrust);

        String name = etName.getText().toString().trim();
        String desc = etDesc.getText().toString().trim();
        String price = etPrice.getText().toString().trim();
        String category = spinnerCategory.getSelectedItem().toString();

        int selectedSizeId = rgSize.getCheckedRadioButtonId();
        int selectedCrustId = rgCrust.getCheckedRadioButtonId();

        String size = selectedSizeId != -1 ? ((RadioButton) findViewById(selectedSizeId)).getText().toString() : "";
        String crust = selectedCrustId != -1 ? ((RadioButton) findViewById(selectedCrustId)).getText().toString() : "";

        // Collect ingredients
        StringBuilder ingredients = new StringBuilder();
        for (int i = 0; i < ingredientsLayout.getChildCount(); i++) {
            View view = ingredientsLayout.getChildAt(i);
            if (view instanceof EditText) {
                String ing = ((EditText) view).getText().toString().trim();
                if (!ing.isEmpty()) {
                    ingredients.append(ing).append(", ");
                }
            }
        }

        Toast.makeText(this,
                "Pizza Saved:\n" +
                        "Name: " + name + "\n" +
                        "Desc: " + desc + "\n" +
                        "Price: " + price + "\n" +
                        "Category: " + category + "\n" +
                        "Size: " + size + "\n" +
                        "Crust: " + crust + "\n" +
                        "Ingredients: " + ingredients,
                Toast.LENGTH_LONG).show();

        // TODO: Upload pizza to Firebase (Firestore + Storage)
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == REQUEST_GALLERY && data != null) {
                selectedImageUri = data.getData();
                try {
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), selectedImageUri);
                    ivPizzaImage.setImageBitmap(bitmap);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else if (requestCode == REQUEST_CAMERA && data != null) {
                capturedImageBitmap = (Bitmap) data.getExtras().get("data");
                ivPizzaImage.setImageBitmap(capturedImageBitmap);
            }
        }
    }
}
