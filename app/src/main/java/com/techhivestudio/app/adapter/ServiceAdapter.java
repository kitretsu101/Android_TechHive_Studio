package com.techhivestudio.app.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.techhivestudio.app.R;
import com.techhivestudio.app.model.Service;

import java.util.List;

/**
 * Adapter for displaying service cards in a grid.
 */
public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ServiceViewHolder> {

    private List<Service> services;

    public ServiceAdapter(List<Service> services) {
        this.services = services;
    }

    @NonNull
    @Override
    public ServiceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_service, parent, false);
        return new ServiceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServiceViewHolder holder, int position) {
        Service service = services.get(position);
        holder.bind(service);
    }

    @Override
    public int getItemCount() {
        return services != null ? services.size() : 0;
    }

    public void updateServices(List<Service> newServices) {
        this.services = newServices;
        notifyDataSetChanged();
    }

    static class ServiceViewHolder extends RecyclerView.ViewHolder {
        private final ImageView iconView;
        private final TextView titleView;
        private final TextView descriptionView;

        ServiceViewHolder(@NonNull View itemView) {
            super(itemView);
            iconView = itemView.findViewById(R.id.service_icon);
            titleView = itemView.findViewById(R.id.service_title);
            descriptionView = itemView.findViewById(R.id.service_description);
        }

        void bind(Service service) {
            iconView.setImageResource(service.getIconResId());
            titleView.setText(service.getTitle());
            descriptionView.setText(service.getDescription());
        }
    }
}
