package com.example.planner;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        FragmentManager fragmentManager = getSupportFragmentManager();

        //switches to display Calendar tab
        Button btnCalendar = findViewById(R.id.btnCalendar);
        btnCalendar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainerView, CalendarFragment.class, null)
                        .setReorderingAllowed(true)
                        .addToBackStack("calendar") // Name can be null
                        .commit();
            }
        });

        //switches to display Assignments tab
        Button btnAssignments = findViewById(R.id.btnAssignments);
        btnAssignments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainerView, AssignmentsFragment.class, null)
                        .setReorderingAllowed(true)
                        .addToBackStack("assignments") // Name can be null
                        .commit();
            }
        });

        //switches to display Calculator tab
        Button btnCalc = findViewById(R.id.btnCalc);
        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainerView, CalculatorFragment.class, null)
                        .setReorderingAllowed(true)
                        .addToBackStack("calc") // Name can be null
                        .commit();
            }
        });
    }


}
