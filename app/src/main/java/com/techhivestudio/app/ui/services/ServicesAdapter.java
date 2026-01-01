package com.techhivestudio.app.ui.services;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.techhivestudio.app.databinding.ItemServiceBinding;
import com.techhivestudio.app.model.ServiceItem;
import java.util.List;

public class ServicesAdapter extends RecyclerView.Adapter<ServicesAdapter.ServiceViewHolder> {

    private final List<ServiceItem> services;

    public ServicesAdapter(List<ServiceItem> services) {
        this.services = services;
    }

    @NonNull
    @Override
    public ServiceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemServiceBinding binding = ItemServiceBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ServiceViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ServiceViewHolder holder, int position) {
        ServiceItem item = services.get(position);
        holder.bind(item);
    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    static class ServiceViewHolder extends RecyclerView.ViewHolder {
        private final ItemServiceBinding binding;

        public ServiceViewHolder(ItemServiceBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(ServiceItem item) {
            binding.textServiceTitle.setText(item.getTitle());
            binding.textServiceDesc.setText(item.getDescription());
            binding.iconService.setImageResource(item.getIconResId());
        }
    }
}
