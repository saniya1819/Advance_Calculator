package com.example.advance_calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {

    EditText result;

    Button zero,one, two, three, four, five, six, seven, eight, nine, equal, clear, plus, sub, div, mul;

    Double res;
    String operator;
    boolean newNumber=false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        result = findViewById(R.id.result);

        zero=findViewById(R.id.zero);
        one = findViewById(R.id.one);
        two = findViewById(R.id.two);
        three = findViewById(R.id.three);
        four = findViewById(R.id.four);
        five = findViewById(R.id.five);
        six = findViewById(R.id.six);
        seven = findViewById(R.id.seven);
        eight = findViewById(R.id.eight);
        nine = findViewById(R.id.nine);

        plus = findViewById(R.id.plus);
        sub = findViewById(R.id.sub);
        mul = findViewById(R.id.mul);
        div = findViewById(R.id.div);

        equal = findViewById(R.id.equal);
        clear = findViewById(R.id.clear);

        zero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (newNumber) {
                    result.setText("");
                    newNumber = false;
                }

                result.append("1");
            }
        });

        one.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (newNumber) {
                    result.setText("");
                    newNumber = false;
                }

                result.append("1");
            }
        });

        two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (newNumber) {
                    result.setText("");
                    newNumber = false;
                }
                result.append("2");
            }
        });

        three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (newNumber) {
                    result.setText("");
                    newNumber = false;
                }
                result.append("3");
            }
        });

        four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (newNumber) {
                    result.setText("");
                    newNumber = false;
                }
                result.append("4");
            }
        });

        five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (newNumber) {
                    result.setText("");
                    newNumber = false;
                }
                result.append("5");
            }
        });

        six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (newNumber) {
                    result.setText("");
                    newNumber = false;
                }
                result.append("6");
            }
        });

        seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (newNumber) {
                    result.setText("");
                    newNumber = false;
                }
                result.append("7");
            }
        });

        eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (newNumber) {
                    result.setText("");
                    newNumber = false;
                }
                result.append("8");
            }
        });

        nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (newNumber) {
                    result.setText("");
                    newNumber = false;
                }
                result.append("9");
            }
        });

        plus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                res = Double.parseDouble(result.getText().toString());
                operator = "+";
                result.setText("+");
                newNumber = true;
            }
        });

        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                res = Double.parseDouble(result.getText().toString());
                operator = "-";
                result.setText("-");
                newNumber = true;
            }
        });

        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                res = Double.parseDouble(result.getText().toString());
                operator = "*";
                result.setText("*");
                newNumber = true;
            }
        });


        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                res = Double.parseDouble(result.getText().toString());
                operator = "/";
                result.setText("/");
                newNumber = true;
            }
        });

        equal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                double second = Double.parseDouble(
                        result.getText().toString()
                );

                double answer = 0;

                if (operator.equals("+")) {
                    answer = res + second;
                }
                else if (operator.equals("-")) {
                    answer = res - second;
                }
                else if (operator.equals("*")) {
                    answer = res * second;
                }
                else if (operator.equals("/")) {

                    if (second == 0) {
                        result.setText("Cannot divide by zero");
                        return;
                    }

                    answer = res / second;
                }

                result.setText(String.valueOf(answer));
            }
        });

        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                result.setText("");
                res = null;
                operator = null;
                newNumber = false;
            }
        });

    }
}
