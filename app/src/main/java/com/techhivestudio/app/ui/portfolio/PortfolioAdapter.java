package com.techhivestudio.app.ui.portfolio;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.techhivestudio.app.databinding.ItemPortfolioBinding;
import com.techhivestudio.app.model.PortfolioItem;
import java.util.List;

public class PortfolioAdapter extends RecyclerView.Adapter<PortfolioAdapter.PortfolioViewHolder> {

    private final List<PortfolioItem> items;

    public PortfolioAdapter(List<PortfolioItem> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public PortfolioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemPortfolioBinding binding = ItemPortfolioBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new PortfolioViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull PortfolioViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class PortfolioViewHolder extends RecyclerView.ViewHolder {
        private final ItemPortfolioBinding binding;

        public PortfolioViewHolder(ItemPortfolioBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(PortfolioItem item) {
            binding.textProjectTitle.setText(item.getTitle());
            binding.chipCategory.setText(item.getCategory());
            // Image loading would go here
        }
    }
}
