package com.example.planner;

import android.app.DatePickerDialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;


public class AssignmentsFragment extends Fragment {

    private SharedViewModel viewModel;
    private ListView assignView;
    private List<Item> list = new ArrayList<>();
    private ArrayAdapter<Item> listAdapter;

    private final String[] proficiency = {"beginner", "intermediate", "advanced", "master"};
    private final String[] itemType = {"exam", "homework"};

    private String inputCourse;
    private String inputType;
    private int inputGrade;
    private String inputProf;
    private String inputDate;

    public AssignmentsFragment() {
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
        return inflater.inflate(R.layout.fragment_assignments, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);

        assignView = view.findViewById(R.id.assignmentList);
        listAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, list);
        assignView.setAdapter(listAdapter);

        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        EditText course = view.findViewById(R.id.courseInput);
        EditText currentGrade = view.findViewById(R.id.gradeInput);


        Spinner profSpn = view.findViewById(R.id.proficiencySpn);
        Spinner typeSpn = view.findViewById(R.id.typeSpn);

        //Proficiency spinner setup
        ArrayAdapter<String> adapterProf = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                proficiency
        );
        adapterProf.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        profSpn.setAdapter(adapterProf);

        //Type spinner setup
        ArrayAdapter<String> adapterType = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                itemType
        );
        adapterType.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        typeSpn.setAdapter(adapterType);

        EditText datePick = view.findViewById(R.id.editTextDate);

        datePick.setOnClickListener(v -> {
            // Get current date as default
            final Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    requireContext(),
                    (datePicker, selectedYear, selectedMonth, selectedDay) -> {
                        String formattedDate;
                        if(selectedDay < 10){
                            if(selectedMonth < 9){
                                formattedDate = selectedYear + "-0" + (selectedMonth + 1) + "-0" + selectedDay;
                            }
                            else{
                                formattedDate = selectedYear + "-" + (selectedMonth + 1) + "-0" + selectedDay;
                            }
                        }
                        else if(selectedMonth < 9) {
                            formattedDate = selectedYear + "-0" + (selectedMonth + 1) + "-" + selectedDay;
                        }
                        else{
                            formattedDate = selectedYear + "-" + (selectedMonth + 1) + "-" + selectedDay;
                        }
                        datePick.setText(formattedDate);
                    },
                    year, month, day
            );

            datePickerDialog.show();
        });

        Button addItem = view.findViewById(R.id.btnCreate);

        addItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                inputCourse = course.getText().toString().trim();
                String rawGradeText = currentGrade.getText().toString().trim();
                inputProf = profSpn.getSelectedItem().toString();
                inputType = typeSpn.getSelectedItem().toString();
                inputDate = datePick.getText().toString();
                if(inputDate.isEmpty()){
                    Toast.makeText(requireContext(), "Please select a due date", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(inputCourse != null && inputProf != null && inputType != null) {
                    try {
                        inputGrade = Integer.parseInt(rawGradeText);
                    } catch (NumberFormatException e) {
                        Toast.makeText(requireContext(), "No grade is that high/low, try again", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    viewModel.addItem(new Item(inputCourse, inputType, inputProf, inputGrade, inputDate));
                    viewModel.prioritySort();
                }
                else{
                    Toast.makeText(requireContext(), "Check inputs and try again", Toast.LENGTH_SHORT).show();
                }
            }
        });

        /* Test sample data if empty
        if (viewModel.getItemList().getValue() == null || viewModel.getItemList().getValue().isEmpty()) {
            List<Item> testData = new ArrayList<>();
            testData.add(new Item("chemistry", "exam", "master", 86, "2026-12-02"));
            testData.add(new Item("chemistry", "exam", "master", 86, "2027-01-30"));
            testData.add(new Item("mathematics", "homework", "intermediate", 55, "2027-02-14"));
            testData.add(new Item("english", "exam", "beginner", 99, "2027-03-30"));
            testData.add(new Item("comp380", "exam", "advanced", 76, "2027-01-04"));
            testData.add(new Item("chemistry", "homework", "master", 13, "2027-02-12"));
            viewModel.setItemList(testData);
            viewModel.prioritySort();
        }
        */

        // Observe list changes
        viewModel.getItemList().observe(getViewLifecycleOwner(), items -> {
            list.clear();
            list.addAll(items);
            listAdapter.notifyDataSetChanged();
        });

    }
}