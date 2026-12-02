package com.example.planner;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SharedViewModel extends ViewModel {
    private final MutableLiveData<List<Item>> itemList = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<Item> selectedItem = new MutableLiveData<>();

    public LiveData<List<Item>> getItemList() {
        return itemList;
    }

    public void setItemList(List<Item> items) {
        itemList.setValue(items);
    }

    public void addItem(Item item) {
        List<Item> current = itemList.getValue();
        if (current != null) {
            current.add(item);
            itemList.setValue(current);
        }
    }

    public void prioritySort() {
        List<Item> current = itemList.getValue();
        if(current != null) {
            List<Item> sorted = new ArrayList<>(current);
            sorted.sort(Comparator.comparing(Item::getPriority));
            Collections.reverse(sorted);
            itemList.setValue(sorted);
        }
    }

    public void selectItem(Item item) {
        selectedItem.setValue(item);
    }

    public LiveData<Item> getSelectedItem() {
        return selectedItem;
    }
}