package com.example.asus.a126;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    private TextView ShowBox;
    private Button Number0, Number1,Number2,Number3,Number4,Number5,Number6,Number7,Number8,Number9;
    private Button Add,Subtract,Multiply,Divide,Equal;
    private Button Reset ,Point;
    double num1 = 0,num2 = 0;
    double result = 0;
    int Operator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ShowBox = (TextView) findViewById(R.id.Show);
        Number0 = (Button) findViewById(R.id.Number0);
        Number1 = (Button) findViewById(R.id.Number1);
        Number2 = (Button) findViewById(R.id.Number2);
        Number3 = (Button) findViewById(R.id.Number3);
        Number4 = (Button) findViewById(R.id.Number4);
        Number5 = (Button) findViewById(R.id.Number5);
        Number6 = (Button) findViewById(R.id.Number6);
        Number7 = (Button) findViewById(R.id.Number7);
        Number8 = (Button) findViewById(R.id.Number8);
        Number9 = (Button) findViewById(R.id.Number9);
        Add = (Button) findViewById(R.id.Add);
        Subtract = (Button) findViewById(R.id.Subtract);
        Multiply = (Button) findViewById(R.id.Multiply);
        Divide = (Button) findViewById(R.id.Divide);
        Equal = (Button) findViewById(R.id.Equal);
        Reset = (Button) findViewById(R.id.Clear);
        Point = (Button) findViewById(R.id.Point);

        OnClick onClick = new OnClick();
        Number0.setOnClickListener(onClick);
        Number1.setOnClickListener(onClick);
        Number2.setOnClickListener(onClick);
        Number3.setOnClickListener(onClick);
        Number4.setOnClickListener(onClick);
        Number5.setOnClickListener(onClick);
        Number6.setOnClickListener(onClick);
        Number7.setOnClickListener(onClick);
        Number8.setOnClickListener(onClick);
        Number9.setOnClickListener(onClick);
        Point.setOnClickListener(onClick);
        Add.setOnClickListener(onClick);
        Subtract.setOnClickListener(onClick);
        Multiply.setOnClickListener(onClick);
        Divide.setOnClickListener(onClick);
        Equal.setOnClickListener(onClick);
        Reset.setOnClickListener(onClick);

    }
    class OnClick implements View.OnClickListener{
        @Override
        public void onClick(View v) {
            switch (v.getId())
            {
                case R.id.Clear:
                    ShowBox.setText(null);
                    break;
                case R.id.Number0:
                    String str0 = ShowBox.getText().toString();
                    str0 += "0";
                    ShowBox.setText(str0);
                    break;
                case R.id.Number1:
                    String str1 = ShowBox.getText().toString();
                    str1 += "1";
                    ShowBox.setText(str1);
                    break;
                case R.id.Number2:
                    String str2 = ShowBox.getText().toString();
                    str2 += "2";
                    ShowBox.setText(str2);
                    break;
                case R.id.Number3:
                    String str3 = ShowBox.getText().toString();
                    str3 += "3";
                    ShowBox.setText(str3);
                    break;
                case R.id.Number4:
                    String str4 = ShowBox.getText().toString();
                    str4 += "4";
                    ShowBox.setText(str4);
                    break;
                case R.id.Number5:
                    String str5 = ShowBox.getText().toString();
                    str5 += "5";
                    ShowBox.setText(str5);
                    break;
                case R.id.Number6:
                    String str6 = ShowBox.getText().toString();
                    str6 += "6";
                    ShowBox.setText(str6);
                    break;
                case R.id.Number7:
                    String str7 = ShowBox.getText().toString();
                    str7 += "7";
                    ShowBox.setText(str7);
                    break;
                case R.id.Number8:
                    String str8 = ShowBox.getText().toString();
                    str8 += "8";
                    ShowBox.setText(str8);
                    break;
                case R.id.Number9:
                    String str9 = ShowBox.getText().toString();
                    str9 += "9";
                    ShowBox.setText(str9);
                    break;
                case R.id.Point:
                    String point = ShowBox.getText().toString();
                    point += ".";
                    ShowBox.setText(point);
                    break;

                case R.id.Add:
                    String add = ShowBox.getText().toString();
                    num1 = Double.valueOf(add);
                    add += "+";
                    ShowBox.setText(null);
                    Operator = 1;
                    break;
                case R.id.Subtract:
                    String subtract = ShowBox.getText().toString();
                    num1 = Double.valueOf(subtract);
                    subtract += "-";
                    ShowBox.setText(null);
                    Operator = 2;
                    break;
                case R.id.Multiply:
                    String multiply = ShowBox.getText().toString();
                    num1 = Double.valueOf(multiply);
                    multiply += "*";
                    ShowBox.setText(null);
                    Operator = 3;
                    break;
                case R.id.Divide:
                    String divide = ShowBox.getText().toString();
                    num1 = Double.valueOf(divide);
                    divide += "/";
                    ShowBox.setText(null);
                    Operator = 4;
                    break;
                case R.id.Equal:
                    String equal = ShowBox.getText().toString();
                    num2 = Double.valueOf(equal);

                    switch (Operator)
                    {
                        case 1:
                            result = num1 + num2;
                            ShowBox.setText(num1 + "+" + num2 + "=" +result);
                            break;
                        case 2:
                            result = num1 - num2;
                            ShowBox.setText(num1 + "-" + num2 + "=" +result);
                            break;
                        case 3:
                            result = num1 * num2;
                            ShowBox.setText(num1 + "*" + num2 + "=" +result);
                            break;
                        case 4:
                            if (num2 == 0)
                            {
                                ShowBox.setText("0");
                            }
                            else {
                                result = num1 / num2;
                                ShowBox.setText(num1 + "/" + num2 + "=" + result);
                            }
                            break;
                    }
                    break;
            }
        }
    }
}
