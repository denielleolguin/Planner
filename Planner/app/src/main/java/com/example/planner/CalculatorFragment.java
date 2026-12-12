package com.example.planner;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;


public class CalculatorFragment extends Fragment {


    public CalculatorFragment() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View gradecalculator = inflater.inflate(R.layout.fragment_calculator, container, false);
        EditText DesiredGrade = gradecalculator.findViewById(R.id.DesiredGradeDecimal);
        EditText GradeWeight = gradecalculator.findViewById(R.id.GradeWeight);
        EditText CurrentGrade = gradecalculator.findViewById(R.id.CurrentGradeDecimal);
        TextView NeededGrade = gradecalculator.findViewById(R.id.GradeCalculation);
        Button confirmgradecalc = gradecalculator.findViewById(R.id.confirmationbutton);
        confirmgradecalc.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                String desirestring = DesiredGrade.getText().toString();
                if (desirestring.isEmpty()){desirestring = "0";}
                double desire = Float.parseFloat(desirestring);
                String currentstring = CurrentGrade.getText().toString();
                if (currentstring.isEmpty()){currentstring = "0";}
                double current = Float.parseFloat(currentstring);
                String weightstring = GradeWeight.getText().toString();
                if (weightstring.isEmpty()){weightstring = "0";}
                double weight = Float.parseFloat(weightstring);
                String finalStatement;
                //check why the app closes when all of the EditTexts are emptyf (desire = 0; current =0; weight = 0;) {finalStatement = "Please input data";}
                double calculation = ((desire-current)*((100-weight)*0.01)/weight)*100;
                if (calculation > 100){finalStatement = "Not Possible";}
                //calculation = current/desire * weight maybe?
                else {finalStatement = "Needed Grade: " + calculation;}
                //try and get the system to print into the terminal the desire,weight, and current strings alongside their corresponding doubles to fix bug
                //System.out.println(desirestring+weightstring+currentstring);
                NeededGrade.setText(finalStatement);
            }
        });
        return gradecalculator;
    }
}
