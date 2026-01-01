package com.techhivestudio.app.ui.portfolio;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.techhivestudio.app.model.PortfolioItem;
import java.util.ArrayList;
import java.util.List;

public class PortfolioViewModel extends ViewModel {

    private final MutableLiveData<List<PortfolioItem>> _portfolioItems;
    public LiveData<List<PortfolioItem>> portfolioItems;

    public PortfolioViewModel() {
        _portfolioItems = new MutableLiveData<>();
        portfolioItems = _portfolioItems;
        loadDummyData();
    }

    private void loadDummyData() {
        List<PortfolioItem> list = new ArrayList<>();
        list.add(new PortfolioItem("NeoBank Finance Dashboard", "Web", "Fintech dashboard...", null));
        list.add(new PortfolioItem("HealthTrack Pro App", "Mobile App", "Healthcare tracking...", null));
        list.add(new PortfolioItem("EcoSmart IoT Solution", "IoT", "Smart home solution...", null));
        list.add(new PortfolioItem("CryptoTrade Exchange", "Web", "Cryptocurrency platform...", null));

        _portfolioItems.setValue(list);
    }
}
