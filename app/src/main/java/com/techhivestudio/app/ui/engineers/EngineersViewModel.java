package com.techhivestudio.app.ui.engineers;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.techhivestudio.app.model.EngineerProfile;
import java.util.ArrayList;
import java.util.List;

public class EngineersViewModel extends ViewModel {

    private final MutableLiveData<List<EngineerProfile>> _engineers;
    public LiveData<List<EngineerProfile>> engineers;

    public EngineersViewModel() {
        _engineers = new MutableLiveData<>();
        engineers = _engineers;
        loadDummyData();
    }

    private void loadDummyData() {
        List<EngineerProfile> list = new ArrayList<>();
        list.add(new EngineerProfile("1", "Alex Rivera", "Full Stack Engineer", "Bio...", "", null, null));
        list.add(new EngineerProfile("2", "Marcus Chen", "AI Specialist", "Bio...", "", null, null));
        list.add(new EngineerProfile("3", "Sarah Miller", "Frontend Architect", "Bio...", "", null, null));
        list.add(new EngineerProfile("4", "James Wilson", "DevOps Engineer", "Bio...", "", null, null));

        _engineers.setValue(list);
    }
}
