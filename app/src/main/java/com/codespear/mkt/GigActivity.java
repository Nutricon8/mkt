package com.codespear.mkt;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.codespear.mkt.data.Inbox;

public class GigActivity extends AppCompatActivity {
    ImageView imagePreview, btnBookmark, btnShare;
    TextView textTitle, textRatings, textPrice, textFeatureOne,
            textFeatureTwo, textFeatureThree,btnCheckout;
    String id;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gig);

        btnCheckout = findViewById(R.id.btnCheckout);
        Intent intent = new Intent();
        id = intent.getStringExtra("id");

        btnCheckout.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Name");
            final View customLayout = getLayoutInflater().inflate(R.layout.success_dialog, null);
            builder.setView(customLayout);
            builder.setPositiveButton("OK", (dialog, which) -> {
                // send data from the AlertDialog to the Activity
                //EditText editText = customLayout.findViewById(R.id.editText);
                //sendDialogDataToActivity(editText.getText().toString());
                dialog.cancel();
            });
            AlertDialog dialog = builder.create();
            dialog.show();
        });
    }
}