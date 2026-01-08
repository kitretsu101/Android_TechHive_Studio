package com.techhivestudio.app.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.techhivestudio.app.MainActivity;
import com.techhivestudio.app.R;
import com.techhivestudio.app.adapter.ServiceAdapter;
import com.techhivestudio.app.data.DataRepository;
import com.techhivestudio.app.model.Service;

import java.util.List;

/**
 * Home screen fragment displaying hero section, services, stats, and CTAs.
 */
public class HomeFragment extends Fragment {

    private RecyclerView servicesRecycler;
    private ServiceAdapter serviceAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupViews(view);
        loadData();
    }

    private void setupViews(View view) {
        // Services RecyclerView
        servicesRecycler = view.findViewById(R.id.services_recycler);
        servicesRecycler.setLayoutManager(new GridLayoutManager(getContext(), 2));
        servicesRecycler.setNestedScrollingEnabled(false);

        // CTA Buttons
        MaterialButton btnStartProject = view.findViewById(R.id.btn_start_project);
        MaterialButton btnViewPortfolio = view.findViewById(R.id.btn_view_portfolio);
        MaterialButton btnCta = view.findViewById(R.id.btn_cta);

        btnViewPortfolio.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToPortfolio();
            }
        });

        btnStartProject.setOnClickListener(v -> {
            // Could open a contact form or external link
            // For now, just navigate to portfolio
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToPortfolio();
            }
        });

        btnCta.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToPortfolio();
            }
        });
    }

    private void loadData() {
        List<Service> services = DataRepository.getInstance().getAllServices();
        serviceAdapter = new ServiceAdapter(services);
        servicesRecycler.setAdapter(serviceAdapter);
    }
}
