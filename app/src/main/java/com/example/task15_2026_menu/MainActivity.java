package com.example.task15_2026_menu;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etNum1, etNum2;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        tvResult = findViewById(R.id.tvResult);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_clear) {
            etNum1.setText("");
            etNum2.setText("");
            tvResult.setText("התוצאה תופיע כאן");

            etNum1.setHint("מספר ראשון");
            etNum1.setHintTextColor(Color.parseColor("#64748B"));
            etNum2.setHint("מספר שני");
            etNum2.setHintTextColor(Color.parseColor("#64748B"));

            return super.onOptionsItemSelected(item);
        }

        etNum1.setHint("מספר ראשון");
        etNum1.setHintTextColor(Color.parseColor("#64748B"));
        etNum2.setHint("מספר שני");
        etNum2.setHintTextColor(Color.parseColor("#64748B"));

        String s1 = etNum1.getText().toString();
        String s2 = etNum2.getText().toString();

        boolean valid = true;
        if (!isValidDouble(s1)) {
            etNum1.setText("");
            etNum1.setHint("קלט לא תקין! נא להזין מספרים חוקיים");
            etNum1.setHintTextColor(Color.RED);
            valid = false;
        }
        if (!isValidDouble(s2)) {
            etNum2.setText("");
            etNum2.setHint("קלט לא תקין! נא להזין מספרים חוקיים");
            etNum2.setHintTextColor(Color.RED);
            valid = false;
        }
        if (!valid) {
            tvResult.setText("שגיאה");
            return super.onOptionsItemSelected(item);
        }


        double num1 = Double.parseDouble(s1);
        double num2 = Double.parseDouble(s2);
        double result = 0;

        if (id == R.id.menu_add) {
            result = num1 + num2;
        } else if (id == R.id.menu_sub) {
            result = num1 - num2;
        } else if (id == R.id.menu_mul) {
            result = num1 * num2;
        } else if (id == R.id.menu_div) {
            if (num2 == 0) {
                etNum2.setText("");
                etNum2.setHint("שגיאה: לא ניתן לחלק באפס!");
                etNum2.setHintTextColor(Color.RED);
                tvResult.setText("שגיאה");
                return true;
            }
            result = num1 / num2;
        }
        tvResult.setText(formatNumber(result));
        return super.onOptionsItemSelected(item);
    }

    public static boolean isValidDouble(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }

        int startIndex = 0;

        if (str.charAt(0) == '-') {
            if (str.length() == 1) {
                return false; // המחרוזת היא רק "-" או "+"
            }
            startIndex = 1;
        }

        boolean hasDecimalPoint = false;
        boolean hasDigits = false;

        for (int i = startIndex; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isDigit(c)) {
                hasDigits = true;
            } else if (c == '.') {
                if (hasDecimalPoint) {
                    return false;
                }
                hasDecimalPoint = true;
            } else {
                return false;
            }
        }
        return hasDigits;
    }

    public static String formatNumber(double num) {
        String text;
        if (num == (int) num) {
            text = String.valueOf((int) num);
        } else {
            text = String.valueOf(num);
        }

        if (text.length() <= 8) {
            return text;
        }

        int power = 0;
        double temp = Math.abs(num);
        while (temp >= 100000) {
            temp = temp / 10;
            power++;
        }
        if (num < 0) {
            temp = -temp;
        }
        String base = String.valueOf((int) temp);
        return base + "e+" + power;
    }
}