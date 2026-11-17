package com.example.planner;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;
import android.widget.EditText;

public class GradeCalculator extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.grade_calculator);
    }
    public void GradeCalculation(){
        EditText DesiredGrade = findViewById(R.id.DesiredGradeDecimal);
        EditText GradeWeight = findViewById(R.id.GradeWeight);
        EditText CurrentGrade = findViewById(R.id.CurrentGradeDecimal);
        TextView NeededGrade = findViewById(R.id.GradeCalculation);
        String desirestring = DesiredGrade.getText().toString();
        float desire = Float.parseFloat(desirestring);
        String currentstring = CurrentGrade.getText().toString();
        float current = Float.parseFloat(currentstring);
        String weightstring = GradeWeight.getText().toString();
        float weight = Float.parseFloat(weightstring);
        float calculation = (current/desire)*weight;
        String finalStatement = "Needed Grade: " + calculation;
        NeededGrade.setText(finalStatement);
    }
}
