package com.techhivestudio.app.ui.engineers;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import com.techhivestudio.app.databinding.FragmentEngineersBinding;
import com.techhivestudio.app.ui.EngineerDetailActivity;
import com.techhivestudio.app.utils.GridSpacingItemDecoration;

public class EngineersFragment extends Fragment {

    private FragmentEngineersBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
            ViewGroup container, Bundle savedInstanceState) {
        EngineersViewModel engineersViewModel = new ViewModelProvider(this).get(EngineersViewModel.class);

        binding = FragmentEngineersBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        binding.recyclerEngineers.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.recyclerEngineers.addItemDecoration(new GridSpacingItemDecoration(2, 32, true));

        engineersViewModel.engineers.observe(getViewLifecycleOwner(), engineers -> {
            EngineersAdapter adapter = new EngineersAdapter(engineers, engineer -> {
                Intent intent = new Intent(getActivity(), EngineerDetailActivity.class);
                intent.putExtra(EngineerDetailActivity.EXTRA_ENGINEER_NAME, engineer.getName());
                intent.putExtra(EngineerDetailActivity.EXTRA_ENGINEER_ROLE, engineer.getRole());
                intent.putExtra(EngineerDetailActivity.EXTRA_ENGINEER_BIO, engineer.getBio());
                startActivity(intent);
            });
            binding.recyclerEngineers.setAdapter(adapter);
        });

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
