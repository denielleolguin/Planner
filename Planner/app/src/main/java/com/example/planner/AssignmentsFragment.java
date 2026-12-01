package com.example.planner;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;
import java.util.List;


public class AssignmentsFragment extends Fragment {

    private SharedViewModel viewModel;
    private ListView assignView;
    private List<Item> list = new ArrayList<>();
    private ArrayAdapter<Item> adapter;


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
        adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, list);
        assignView.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);

        // Test sample data if empty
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

        // Observe list changes
        viewModel.getItemList().observe(getViewLifecycleOwner(), items -> {
            list.clear();
            list.addAll(items);
            adapter.notifyDataSetChanged();
        });

    }
}