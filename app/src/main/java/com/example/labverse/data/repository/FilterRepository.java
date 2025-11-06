package com.example.labverse.data.repository;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;


import com.example.labverse.data.model.FilterState;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class FilterRepository {

    private final MutableLiveData<FilterState> _filterState = new MutableLiveData<>();
    public LiveData<FilterState> filterState = _filterState;

    @Inject
    public FilterRepository() {
        _filterState.setValue(FilterState.createDefault());
    }

    /**
     * Áp dụng filter mới. Bất kỳ ai "observe" LiveData này sẽ được thông báo.
     */
    public void applyFilter(FilterState newState) {
        _filterState.setValue(newState);
    }

    /**
     * Lấy giá trị filter hiện tại (non-Live)
     */
    public FilterState getCurrentFilterState() {
        return _filterState.getValue();
    }
}