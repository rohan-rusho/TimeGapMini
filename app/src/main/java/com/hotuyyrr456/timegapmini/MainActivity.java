package com.hotuyyrr456.timegapmini;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTimeA, editTextTimeB;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTimeA = findViewById(R.id.editTextTimeA);
        editTextTimeB = findViewById(R.id.editTextTimeB);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        resultCard = findViewById(R.id.resultCard);
        textResult = findViewById(R.id.textResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Time gap will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateGap();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateGap() {
        String timeAStr = editTextTimeA.getText().toString().trim();
        String timeBStr = editTextTimeB.getText().toString().trim();

        if (timeAStr.isEmpty() || timeBStr.isEmpty()) {
            Toast.makeText(this, "Enter both Time A and Time B in HH:mm format.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            String[] partsA = timeAStr.split(":");
            String[] partsB = timeBStr.split(":");

            if (partsA.length != 2 || partsB.length != 2) {
                Toast.makeText(this, "Use format: HH:mm", Toast.LENGTH_SHORT).show();
                return;
            }

            int hourA = Integer.parseInt(partsA[0]);
            int minA = Integer.parseInt(partsA[1]);
            int hourB = Integer.parseInt(partsB[0]);
            int minB = Integer.parseInt(partsB[1]);

            if (hourA < 0 || hourA > 23 || minA < 0 || minA > 59 ||
                    hourB < 0 || hourB > 23 || minB < 0 || minB > 59) {
                resultText = "Please enter valid time values.";
            } else {
                int totalMinA = hourA * 60 + minA;
                int totalMinB = hourB * 60 + minB;
                int gapMinutes = Math.abs(totalMinB - totalMinA);

                int hours = gapMinutes / 60;
                int minutes = gapMinutes % 60;

                resultText = "Time A: " + timeAStr + "\n"
                        + "Time B: " + timeBStr + "\n"
                        + "Gap: " + gapMinutes + " minutes\n"
                        + "Or: " + hours + "h " + minutes + "m";
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid time format. Use HH:mm", Toast.LENGTH_SHORT).show();
            return;
        }

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TimeGapMini Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextTimeA.setText("");
        editTextTimeB.setText("");
        resultText = "";
        textResult.setText("Time gap will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}