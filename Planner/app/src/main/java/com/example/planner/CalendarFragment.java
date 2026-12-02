package com.example.planner;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.CalendarView;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.List;


public class CalendarFragment extends Fragment {

    private SharedViewModel viewModel;

    private final List<Item> list = new ArrayList<>();
    private ArrayAdapter<Item> adapter;

    private final List<Item> perDay = new ArrayList<>();
    private ArrayAdapter<Item> perDayAdapter;

    public CalendarFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view1 = inflater.inflate(R.layout.fragment_calendar, container, false);

        CalendarView calendar = view1.findViewById(R.id.calendar);
        TextView dateView = view1.findViewById(R.id.date_view);
        ListView assignView = view1.findViewById(R.id.assignmentList);

        adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, list);
        perDayAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, perDay);
        assignView.setAdapter(perDayAdapter);

        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        calendar.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(CalendarView view, int year, int month, int dayOfMonth) {
                String date;
                if(dayOfMonth < 10){
                    if(month < 9){
                        date = year + "-0" + (month + 1) + "-0" + dayOfMonth;
                    }
                    else{
                        date = year + "-" + (month + 1) + "-0" + dayOfMonth;
                    }
                }
                else if(month < 9) {
                    date = year + "-0" + (month + 1) + "-" + dayOfMonth;
                }
                else {
                    date = year + "-" + (month + 1) + "-" + dayOfMonth;
                }
                dateView.setText(date);

                List<Item> current = viewModel.getItemList().getValue();
                if(current == null){
                    return;
                }
                perDay.clear();
                for(Item item : current){
                    if(date.equals(item.getDate())){
                        perDay.add(item);
                    }
                }

                assignView.setAdapter(perDayAdapter);
                perDayAdapter.notifyDataSetChanged();

            }
        });

        viewModel.getItemList().observe(getViewLifecycleOwner(), items -> {
            if(items == null){
                return;
            }
            list.clear();
            list.addAll(items);
            adapter.notifyDataSetChanged();
        });

        return view1;
    }
}