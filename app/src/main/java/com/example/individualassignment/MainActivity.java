package com.example.individualassignment;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    private EditText vehiclePrice, downPayment, interestRate, loanPeriod;
    private TextView loanAmount, totalInterest, monthlyPayment, totalPayment;
    private Button calculateButton, backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Loan Calculator");

        vehiclePrice = findViewById(R.id.vehiclePrice);
        downPayment = findViewById(R.id.downPayment);
        interestRate = findViewById(R.id.interestRate);
        loanPeriod = findViewById(R.id.loanPeriod);
        calculateButton = findViewById(R.id.calculateButton);
        loanAmount = findViewById(R.id.loanAmount);
        totalInterest = findViewById(R.id.totalInterest);
        monthlyPayment = findViewById(R.id.monthlyPayment);
        totalPayment = findViewById(R.id.totalPayment);
        backButton = findViewById(R.id.backButton);

        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateLoan();
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void calculateLoan() {
        String vehiclePriceStr = vehiclePrice.getText().toString();
        String downPaymentStr = downPayment.getText().toString();
        String interestRateStr = interestRate.getText().toString();
        String loanPeriodStr = loanPeriod.getText().toString();

        if (vehiclePriceStr.isEmpty() || downPaymentStr.isEmpty() || interestRateStr.isEmpty() || loanPeriodStr.isEmpty()) {
            Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double vehiclePriceValue = Double.parseDouble(vehiclePriceStr);
        double downPaymentValue = Double.parseDouble(downPaymentStr);
        double interestRateValue = Double.parseDouble(interestRateStr);
        int loanPeriodValue = Integer.parseInt(loanPeriodStr);

        if (downPaymentValue > vehiclePriceValue) {
            Toast.makeText(this, "Down payment cannot be greater than vehicle price", Toast.LENGTH_SHORT).show();
            loanAmount.setText("");
            totalInterest.setText("");
            monthlyPayment.setText("");
            totalPayment.setText("");
            return;
        }

        double loan = vehiclePriceValue - downPaymentValue;
        double interest = loan * (interestRateValue / 100) * loanPeriodValue;
        double totalLoan = loan + interest;
        double monthly = totalLoan / (loanPeriodValue * 12);

        loanAmount.setText(String.format("%.2f", loan));
        totalInterest.setText(String.format("%.2f", interest));
        monthlyPayment.setText(String.format("%.2f", monthly));
        totalPayment.setText(String.format("%.2f", totalLoan));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.home) {
            startActivity(new Intent(this, HomeActivity.class));
            return true;
        } else if (id == R.id.abt) {
            startActivity(new Intent(this, AboutActivity.class));
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
