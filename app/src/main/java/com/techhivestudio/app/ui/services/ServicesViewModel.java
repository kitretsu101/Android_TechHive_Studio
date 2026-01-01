package com.techhivestudio.app.ui.services;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.techhivestudio.app.R;
import com.techhivestudio.app.model.ServiceItem;
import java.util.ArrayList;
import java.util.List;

public class ServicesViewModel extends ViewModel {

    private final MutableLiveData<List<ServiceItem>> _services;
    public LiveData<List<ServiceItem>> services;

    public ServicesViewModel() {
        _services = new MutableLiveData<>();
        services = _services;
        loadDummyData();
    }

    private void loadDummyData() {
        List<ServiceItem> list = new ArrayList<>();
        list.add(new ServiceItem("Custom Software Development",
                "Tailored solutions to meet your specific business needs using cutting-edge technologies.",
                R.drawable.ic_dashboard, null));
        list.add(new ServiceItem("Web Application Development",
                "Scalable, responsive, and high-performance web apps built with modern frameworks.",
                R.drawable.ic_dashboard, null));
        list.add(new ServiceItem("Mobile App Development",
                "Native and cross-platform mobile applications that provide intuitive user experiences.",
                R.drawable.ic_people, null));
        list.add(new ServiceItem("UI/UX Design",
                "User-centric design that combines aesthetics with functionality for maximum engagement.",
                R.drawable.ic_home, null));

        _services.setValue(list);
    }
}
