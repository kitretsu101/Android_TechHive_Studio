package com.techhivestudio.app.ui.portfolio;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.techhivestudio.app.R;
import com.techhivestudio.app.adapter.ProjectAdapter;
import com.techhivestudio.app.data.DataRepository;
import com.techhivestudio.app.model.Project;

import java.util.List;

/**
 * Portfolio screen fragment displaying case study project cards.
 */
public class PortfolioFragment extends Fragment {

    private RecyclerView portfolioRecycler;
    private ProjectAdapter projectAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_portfolio, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupViews(view);
        loadData();
    }

    private void setupViews(View view) {
        portfolioRecycler = view.findViewById(R.id.portfolio_recycler);
        portfolioRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
    }

    private void loadData() {
        List<Project> projects = DataRepository.getInstance().getAllProjects();
        projectAdapter = new ProjectAdapter(projects);
        portfolioRecycler.setAdapter(projectAdapter);
    }
}
