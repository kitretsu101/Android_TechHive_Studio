package com.techhivestudio.app.ui.engineers;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.techhivestudio.app.R;
import com.techhivestudio.app.adapter.EngineerAdapter;
import com.techhivestudio.app.data.DataRepository;
import com.techhivestudio.app.model.Engineer;

import java.util.List;

/**
 * Engineers list fragment with category filtering.
 */
public class EngineersFragment extends Fragment implements EngineerAdapter.OnEngineerClickListener {

    private RecyclerView engineersRecycler;
    private EngineerAdapter engineerAdapter;
    private ChipGroup filterChipGroup;
    private String currentFilter = "All";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_engineers, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupViews(view);
        setupFilters();
        loadData();
    }

    private void setupViews(View view) {
        engineersRecycler = view.findViewById(R.id.engineers_recycler);
        engineersRecycler.setLayoutManager(new GridLayoutManager(getContext(), 2));

        filterChipGroup = view.findViewById(R.id.filter_chip_group);
    }

    private void setupFilters() {
        filterChipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty())
                return;

            int checkedId = checkedIds.get(0);
            Chip chip = filterChipGroup.findViewById(checkedId);
            if (chip != null) {
                String filterText = chip.getText().toString();
                currentFilter = filterText;
                filterEngineers(filterText);

                // Update chip styles
                updateChipStyles(checkedId);
            }
        });
    }

    private void updateChipStyles(int selectedId) {
        for (int i = 0; i < filterChipGroup.getChildCount(); i++) {
            Chip chip = (Chip) filterChipGroup.getChildAt(i);
            if (chip.getId() == selectedId) {
                chip.setChipBackgroundColorResource(R.color.chipBackgroundSelected);
                chip.setTextColor(getResources().getColor(R.color.chipTextSelected, null));
            } else {
                chip.setChipBackgroundColorResource(R.color.chipBackground);
                chip.setTextColor(getResources().getColor(R.color.chipText, null));
            }
        }
    }

    private void loadData() {
        List<Engineer> engineers = DataRepository.getInstance().getAllEngineers();
        engineerAdapter = new EngineerAdapter(engineers, this);
        engineersRecycler.setAdapter(engineerAdapter);
    }

    private void filterEngineers(String category) {
        List<Engineer> filtered;
        if (category.equals("All")) {
            filtered = DataRepository.getInstance().getAllEngineers();
        } else {
            filtered = DataRepository.getInstance().getEngineersByCategory(category);
        }
        engineerAdapter.updateEngineers(filtered);
    }

    @Override
    public void onEngineerClick(Engineer engineer) {
        Intent intent = new Intent(getContext(), EngineerProfileActivity.class);
        intent.putExtra(EngineerProfileActivity.EXTRA_ENGINEER_ID, engineer.getId());
        startActivity(intent);
    }
}
