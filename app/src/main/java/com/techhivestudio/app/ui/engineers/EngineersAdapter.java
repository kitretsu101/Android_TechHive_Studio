package com.techhivestudio.app.ui.engineers;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.techhivestudio.app.databinding.ItemEngineerBinding;
import com.techhivestudio.app.model.EngineerProfile;
import java.util.List;

public class EngineersAdapter extends RecyclerView.Adapter<EngineersAdapter.EngineerViewHolder> {

    private final List<EngineerProfile> engineers;
    private final OnEngineerClickListener listener;

    public interface OnEngineerClickListener {
        void onEngineerClick(EngineerProfile engineer);
    }

    public EngineersAdapter(List<EngineerProfile> engineers, OnEngineerClickListener listener) {
        this.engineers = engineers;
        this.listener = listener;
    }

    @NonNull
    @Override
    public EngineerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemEngineerBinding binding = ItemEngineerBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new EngineerViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull EngineerViewHolder holder, int position) {
        holder.bind(engineers.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return engineers.size();
    }

    static class EngineerViewHolder extends RecyclerView.ViewHolder {
        private final ItemEngineerBinding binding;

        public EngineerViewHolder(ItemEngineerBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(EngineerProfile engineer, OnEngineerClickListener listener) {
            binding.textEngineerName.setText(engineer.getName());
            binding.textEngineerRole.setText(engineer.getRole());
            binding.getRoot().setOnClickListener(v -> listener.onEngineerClick(engineer));
        }
    }
}
