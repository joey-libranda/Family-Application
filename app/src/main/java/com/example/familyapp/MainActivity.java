package com.example.familyapp;

import android.os.Bundle;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RadioGroup genderTypeGroup;
    private RadioButton rbMale, rbFemale;
    private CheckBox cbFather, cbMother, cb1stSon, cb2ndSon, cb3rdSon, cbDaughter, cbYoungest;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        genderTypeGroup = findViewById(R.id.genderTypeGroup);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);

        cbFather = findViewById(R.id.cbFather);
        cbMother = findViewById(R.id.cbMother);
        cb1stSon = findViewById(R.id.cb1stSon);
        cb2ndSon = findViewById(R.id.cb2ndSon);
        cb3rdSon = findViewById(R.id.cb3rdSon);
        cbDaughter = findViewById(R.id.cbDaughter);
        cbYoungest = findViewById(R.id.cbYoungest);

        btnSubmit = findViewById(R.id.btnSubmit);

        // Set default selection
        rbMale.setChecked(true);
        updateRadioButtonStyle();

        // Radio button selection listener
        genderTypeGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                updateRadioButtonStyle();
            }
        });

        // Order Now button click listener
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                processOrder();
            }
        });
    }

    private void updateRadioButtonStyle() {
        // Reset both radio buttons to default state
        rbMale.setAlpha(0.3f);
        rbMale.setScaleX(1.0f);
        rbMale.setScaleY(1.0f);

        rbFemale.setAlpha(0.3f);
        rbFemale.setScaleX(1.0f);
        rbFemale.setScaleY(1.0f);

        // Highlight the selected radio button
        if (rbMale.isChecked()) {
            rbMale.setAlpha(1.0f);
            rbMale.setScaleX(1.05f);
            rbMale.setScaleY(1.05f);
        } else if (rbFemale.isChecked()) {
            rbFemale.setAlpha(1.0f);
            rbFemale.setScaleX(1.05f);
            rbFemale.setScaleY(1.05f);
        }
    }

    private void processOrder() {
        // Get selected order type
        String genderType = rbMale.isChecked() ? "Male" : "Female";

        // Get selected menu items
        ArrayList<String> selectedMember = new ArrayList<>();

        if (cbFather.isChecked()) {
            selectedMember.add("Benigno");
        }
        if (cbMother.isChecked()) {
            selectedMember.add("Dolores");
        }
        if (cb1stSon.isChecked()) {
            selectedMember.add("Kent");
        }
        if (cb2ndSon.isChecked()) {
            selectedMember.add("Ian");
        }
        if (cb3rdSon.isChecked()) {
            selectedMember.add("Neil");
        }
        if (cbDaughter.isChecked()) {
            selectedMember.add("Iris");
        }
        if (cbYoungest.isChecked()) {
            selectedMember.add("Joey");
        }

        // Create toast message
        String message;
        if (selectedMember.isEmpty()) {
            message = "Please select at least one family member!";
        } else {
            message = "Gender: " + genderType + "\n" +
                    "Name: " + String.join(", ", selectedMember) + "\n" +
                    "Submit Successfully!";
        }

        Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show();
    }
}