package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView txtDisplay;
    double firstNumber = 0;
    String operator = "";

    Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;
    Button btnAC, btnPlus, btnMinus, btnmultiply, btnDivide, btnEqual, btnDot, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtDisplay = findViewById(R.id.txtDisplay);

        btn0 = findViewById(R.id.btn0);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);
        btn8 = findViewById(R.id.btn8);
        btn9 = findViewById(R.id.btn9);

        btnAC = findViewById(R.id.btnAC);
        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnDivide = findViewById(R.id.btnDivide);
        btnEqual = findViewById(R.id.btnEqual);
        btnDot = findViewById(R.id.btnDot);
        btnBack = findViewById(R.id.btnback);
        btnmultiply = findViewById(R.id.btnmultiply);

        buttonclick(btn0);
        buttonclick(btn1);
        buttonclick(btn2);
        buttonclick(btn3);
        buttonclick(btn4);
        buttonclick(btn5);
        buttonclick(btn6);
        buttonclick(btn7);
        buttonclick(btn8);
        buttonclick(btn9);
        buttonclick(btnAC);
        buttonclick(btnBack);
        buttonclick(btnDivide);
        buttonclick(btnDot);
        buttonclick(btnEqual);
        buttonclick(btnMinus);
        buttonclick(btnmultiply);
        buttonclick(btnPlus);
    }

    void buttonclick(Button id) {

        id.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String buttontext = id.getText().toString();
                String store = txtDisplay.getText().toString();


                if (buttontext.equals("AC")) {
                    txtDisplay.setText("0");
                    firstNumber = 0;
                    operator = "";
                    return;
                }

                if (buttontext.equals("⌫")) {

                    if (!store.isEmpty() && !store.equals("0")) {

                        String store2 = store.substring(0, store.length() - 1);

                        if (store2.isEmpty()) {
                            txtDisplay.setText("0");
                        } else {
                            txtDisplay.setText(store2);
                        }
                    }

                    return;
                }

                if (buttontext.equals(".")) {

                    if (!store.contains(".")) {

                        if (store.isEmpty() || store.equals("0")) {
                            txtDisplay.setText("0.");
                        } else {
                            txtDisplay.setText(store + ".");
                        }
                    }

                    return;
                }

                if (id == btnPlus) {

                    if (!store.isEmpty() && !store.equals("0")) {
                        firstNumber = Double.parseDouble(store);
                        operator = "+";
                        txtDisplay.setText("");
                    }

                    return;
                }

                if (id == btnMinus) {

                    if (!store.isEmpty() && !store.equals("0")) {
                        firstNumber = Double.parseDouble(store);
                        operator = "-";
                        txtDisplay.setText("");
                    }

                    return;
                }

                if (id == btnmultiply) {

                    if (!store.isEmpty() && !store.equals("0")) {
                        firstNumber = Double.parseDouble(store);
                        operator = "*";
                        txtDisplay.setText("");
                    }

                    return;
                }

                if (id == btnDivide) {

                    if (!store.isEmpty() && !store.equals("0")) {
                        firstNumber = Double.parseDouble(store);
                        operator = "/";
                        txtDisplay.setText("");
                    }

                    return;
                }


                if (id == btnEqual) {

                    if (!store.isEmpty()) {

                        double secondNumber = Double.parseDouble(store);
                        double result = 0;

                        if (operator.equals("+")) {
                            result = firstNumber + secondNumber;
                        }

                        if (operator.equals("-")) {
                            result = firstNumber - secondNumber;
                        }

                        if (operator.equals("*")) {
                            result = firstNumber * secondNumber;
                        }

                        if (operator.equals("/")) {

                            if (secondNumber == 0) {
                                txtDisplay.setText("Error");
                                return;
                            }

                            result = firstNumber / secondNumber;
                        }

                        if (result == (int) result) {
                            txtDisplay.setText(String.valueOf((int) result));
                        } else {
                            txtDisplay.setText(String.valueOf(result));
                        }

                        operator = "";
                    }

                    return;
                }

                if (store.equals("0")) {
                    store = "";
                }

                store = store + buttontext;
                txtDisplay.setText(store);
            }
        });
    }}