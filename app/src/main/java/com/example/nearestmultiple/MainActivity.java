package com.example.nearestmultiple;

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
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextNumber, editTextBase;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNumber = findViewById(R.id.editTextNumber);
        editTextBase = findViewById(R.id.editTextBase);
        btnCalculate = findViewById(R.id.btnCalculateNearestMultiple);
        btnCopy = findViewById(R.id.btnCopyNearestMultiple);
        btnShare = findViewById(R.id.btnShareNearestMultiple);
        btnReset = findViewById(R.id.btnResetNearestMultiple);
        resultCard = findViewById(R.id.resultCardNearestMultiple);
        textResult = findViewById(R.id.textNearestMultipleResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateNearestMultiple());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateNearestMultiple() {
        String numStr = editTextNumber.getText().toString().trim();
        String baseStr = editTextBase.getText().toString().trim();

        if (numStr.isEmpty() || baseStr.isEmpty()) {
            Toast.makeText(this, "Enter both number and base.", Toast.LENGTH_SHORT).show();
            return;
        }

        double number, base;
        try {
            number = Double.parseDouble(numStr.replaceAll("[^0-9.\\-]", ""));
            base = Double.parseDouble(baseStr.replaceAll("[^0-9.\\-]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (base == 0) {
            Toast.makeText(this, "Base must not be zero.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Nearest multiple formula
        double quotient = number / base;
        long nearestMultiple = Math.round(quotient) * (long)Math.abs(base);
        // Retain the original sign for negative bases
        if(base < 0) nearestMultiple = -nearestMultiple;

        DecimalFormat df = new DecimalFormat("#.######");
        resultText = "Nearest multiple = " + df.format(nearestMultiple);

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("NearestMultiple Result", resultText);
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
        editTextNumber.setText("");
        editTextBase.setText("");
        resultText = "";
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}