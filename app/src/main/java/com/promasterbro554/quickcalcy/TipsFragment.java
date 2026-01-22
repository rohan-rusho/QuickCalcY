package com.promasterbro554.quickcalcy;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

public class TipsFragment extends Fragment {

    private EditText editTextBillAmount, editTextTipPercentage;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tips, container, false);

        editTextBillAmount = view.findViewById(R.id.editTextBillAmount);
        editTextTipPercentage = view.findViewById(R.id.editTextTipPercentage);
        btnCalculate = view.findViewById(R.id.btnCalculate);
        btnCopy = view.findViewById(R.id.btnCopy);
        btnShare = view.findViewById(R.id.btnShare);
        btnReset = view.findViewById(R.id.btnReset);
        resultCard = view.findViewById(R.id.resultCard);
        textResult = view.findViewById(R.id.textResult);

        resultCard.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateTip());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());

        return view;
    }

    private void calculateTip() {
        String billAmountStr = editTextBillAmount.getText().toString().trim();
        String tipPercentageStr = editTextTipPercentage.getText().toString().trim();

        if (billAmountStr.isEmpty() || tipPercentageStr.isEmpty()) {
            Toast.makeText(getContext(), "Please enter all fields.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double billAmount = Double.parseDouble(billAmountStr);
            int tipPercentage = Integer.parseInt(tipPercentageStr);

            if (billAmount <= 0 || tipPercentage <= 0) {
                Toast.makeText(getContext(), "Please enter positive values.", Toast.LENGTH_SHORT).show();
                return;
            }

            double tipAmount = billAmount * tipPercentage / 100;
            double totalAmount = billAmount + tipAmount;

            resultText = "Tip Amount: $" + String.format("%.2f", tipAmount) +
                    "\nTotal Bill: $" + String.format("%.2f", totalAmount);

            textResult.setText(resultText);
            resultCard.setVisibility(View.VISIBLE);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);

        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getActivity().getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Tip Calculator Result", resultText);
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
        editTextBillAmount.setText("");
        editTextTipPercentage.setText("");
        resultText = "";
        resultCard.setVisibility(View.GONE);
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}