package com.example.planner;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CalculatorFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CalculatorFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public CalculatorFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment CalculatorFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static CalculatorFragment newInstance(String param1, String param2) {
        CalculatorFragment fragment = new CalculatorFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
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
        confirmgradecalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String desirestring = DesiredGrade.getText().toString();
                float desire = Float.parseFloat(desirestring);
                if (desirestring.isEmpty()){
                    desire = 0;
                }
                String currentstring = CurrentGrade.getText().toString();
                float current = Float.parseFloat(currentstring);
                if (currentstring.isEmpty()){
                    current = 0;
                }
                String weightstring = GradeWeight.getText().toString();
                float weight = Float.parseFloat(weightstring);
                if (weightstring.isEmpty()){
                    weight = 0;
                }
                //I'll fix the calculations to be a lot better currently it can calculate it's just garbage at it.
                float calculation = (desire/current)*weight;
                String finalStatement = "Needed Grade: " + calculation;
                NeededGrade.setText(finalStatement);
            }
        });
        return gradecalculator;
    }
}
