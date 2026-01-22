package com.promasterbro554.quickcalcy;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

public class UnitsFragment extends Fragment {

    private EditText editTextValue;
    private Spinner spinnerFromUnit, spinnerToUnit;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_units, container, false);

        editTextValue = view.findViewById(R.id.editTextValue);
        spinnerFromUnit = view.findViewById(R.id.spinnerFromUnit);
        spinnerToUnit = view.findViewById(R.id.spinnerToUnit);
        btnCalculate = view.findViewById(R.id.btnCalculate);
        btnCopy = view.findViewById(R.id.btnCopy);
        btnShare = view.findViewById(R.id.btnShare);
        btnReset = view.findViewById(R.id.btnReset);
        resultCard = view.findViewById(R.id.resultCard);
        textResult = view.findViewById(R.id.textResult);

        String[] units = {"Kilometers", "Miles", "Celsius", "Fahrenheit"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_dropdown_item, units);
        spinnerFromUnit.setAdapter(adapter);
        spinnerToUnit.setAdapter(adapter);

        resultCard.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateUnits());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());

        return view;
    }

    private void calculateUnits() {
        String valueStr = editTextValue.getText().toString().trim();
        if (valueStr.isEmpty()) {
            Toast.makeText(getContext(), "Please enter a value.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double value = Double.parseDouble(valueStr);
            String fromUnit = spinnerFromUnit.getSelectedItem().toString();
            String toUnit = spinnerToUnit.getSelectedItem().toString();
            double result = 0;

            if (fromUnit.equals("Kilometers") && toUnit.equals("Miles")) {
                result = value * 0.621371;
            } else if (fromUnit.equals("Miles") && toUnit.equals("Kilometers")) {
                result = value / 0.621371;
            } else if (fromUnit.equals("Celsius") && toUnit.equals("Fahrenheit")) {
                result = (value * 9 / 5) + 32;
            } else if (fromUnit.equals("Fahrenheit") && toUnit.equals("Celsius")) {
                result = (value - 32) * 5 / 9;
            } else {
                Toast.makeText(getContext(), "Invalid conversion.", Toast.LENGTH_SHORT).show();
                return;
            }

            resultText = String.format("%.2f", value) + " " + fromUnit + " is " + String.format("%.2f", result) + " " + toUnit;
            textResult.setText(resultText);
            resultCard.setVisibility(View.VISIBLE);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);

        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Please enter a valid number.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getActivity().getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Unit Converter Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(getContext(), "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextValue.setText("");
        resultText = "";
        resultCard.setVisibility(View.GONE);
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}