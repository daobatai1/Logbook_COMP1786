package com.example.calculatorapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class MainActivity extends AppCompatActivity {

    private TextView txtInput;
    private TextView txtResult;

    private boolean isLastCharOperator = false;
    private boolean isResultDisplayed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtInput = findViewById(R.id.txtInput);
        txtResult = findViewById(R.id.txtResult);

        setNumericOnClickListener();
        setOperatorOnClickListener();
    }

    private void setNumericOnClickListener() {
        int[] numberButtons = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};

        View.OnClickListener listener = v -> {
            Button button = (Button) v;

            if (isResultDisplayed) {
                txtInput.setText(button.getText().toString());
                txtResult.setText("");
                isResultDisplayed = false;
            } else {
                txtInput.append(button.getText().toString());
            }
            isLastCharOperator = false;
        };

        for (int id : numberButtons) {
            findViewById(id).setOnClickListener(listener);
        }
    }

    private void setOperatorOnClickListener() {
        View.OnClickListener listener = v -> {
            if (txtInput.length() == 0 || isLastCharOperator) return;

            Button button = (Button) v;
            txtInput.append(button.getText().toString());
            isLastCharOperator = true;
            isResultDisplayed = false;
        };

        findViewById(R.id.btnAdd).setOnClickListener(listener);
        findViewById(R.id.btnSub).setOnClickListener(listener);
        findViewById(R.id.btnMul).setOnClickListener(listener);
        findViewById(R.id.btnDiv).setOnClickListener(listener);

        findViewById(R.id.btnC).setOnClickListener(v -> {
            txtInput.setText("");
            txtResult.setText("");
            isLastCharOperator = false;
            isResultDisplayed = false;
        });

        findViewById(R.id.btnEqual).setOnClickListener(v -> {
            if (isLastCharOperator || txtInput.length() == 0) return;

            String expressionString = txtInput.getText().toString();

            try {
                Expression expression = new ExpressionBuilder(expressionString).build();
                double result = expression.evaluate();

                String resultString;
                if (result == (long) result) {
                    resultString = String.format("%d", (long) result);
                } else {
                    resultString = String.format("%s", result);
                }

                txtResult.setText(expressionString + "=");
                txtInput.setText(resultString);

                isResultDisplayed = true;
                isLastCharOperator = false;

            } catch (Exception ex) {
                txtInput.setText("Error");
                txtResult.setText("");
                isResultDisplayed = true;
                isLastCharOperator = false;
            }
        });
    }
}
