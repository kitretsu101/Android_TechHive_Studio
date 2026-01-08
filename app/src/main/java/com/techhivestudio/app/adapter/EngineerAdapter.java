package com.techhivestudio.app.adapter;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.techhivestudio.app.R;
import com.techhivestudio.app.model.Engineer;

import java.util.List;

/**
 * Adapter for displaying engineer cards in a grid.
 */
public class EngineerAdapter extends RecyclerView.Adapter<EngineerAdapter.EngineerViewHolder> {

    private List<Engineer> engineers;
    private OnEngineerClickListener listener;

    public interface OnEngineerClickListener {
        void onEngineerClick(Engineer engineer);
    }

    public EngineerAdapter(List<Engineer> engineers, OnEngineerClickListener listener) {
        this.engineers = engineers;
        this.listener = listener;
    }

    @NonNull
    @Override
    public EngineerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_engineer, parent, false);
        return new EngineerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EngineerViewHolder holder, int position) {
        Engineer engineer = engineers.get(position);
        holder.bind(engineer, listener);
    }

    @Override
    public int getItemCount() {
        return engineers != null ? engineers.size() : 0;
    }

    public void updateEngineers(List<Engineer> newEngineers) {
        this.engineers = newEngineers;
        notifyDataSetChanged();
    }

    static class EngineerViewHolder extends RecyclerView.ViewHolder {
        private final MaterialCardView cardView;
        private final ImageView imageView;
        private final TextView nameView;
        private final TextView roleView;
        private final TextView bioView;
        private final TextView categoryBadge;
        private final ChipGroup skillsGroup;

        EngineerViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.engineer_card);
            imageView = itemView.findViewById(R.id.engineer_image);
            nameView = itemView.findViewById(R.id.engineer_name);
            roleView = itemView.findViewById(R.id.engineer_role);
            bioView = itemView.findViewById(R.id.engineer_bio);
            categoryBadge = itemView.findViewById(R.id.engineer_category_badge);
            skillsGroup = itemView.findViewById(R.id.skills_chip_group);
        }

        void bind(Engineer engineer, OnEngineerClickListener listener) {
            nameView.setText(engineer.getName());
            roleView.setText(engineer.getRole());
            bioView.setText(engineer.getShortBio());
            categoryBadge.setText(engineer.getCategory());

            // Set category badge color
            Context context = itemView.getContext();
            int badgeColor = getCategoryColor(context, engineer.getCategory());
            categoryBadge.setBackgroundTintList(ColorStateList.valueOf(badgeColor));

            // Set placeholder avatar with first letter
            imageView.setImageResource(R.drawable.bg_circle);

            // Add skill chips (limit to 3 for card view)
            skillsGroup.removeAllViews();
            List<String> skills = engineer.getSkills();
            if (skills != null) {
                int maxChips = Math.min(skills.size(), 3);
                for (int i = 0; i < maxChips; i++) {
                    Chip chip = new Chip(context);
                    chip.setText(skills.get(i));
                    chip.setTextSize(10);
                    chip.setChipMinHeight(24);
                    chip.setChipBackgroundColorResource(R.color.chipBackground);
                    chip.setTextColor(ContextCompat.getColor(context, R.color.textSecondary));
                    chip.setClickable(false);
                    skillsGroup.addView(chip);
                }
            }

            // Click listener
            cardView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onEngineerClick(engineer);
                }
            });
        }

        private int getCategoryColor(Context context, String category) {
            switch (category) {
                case "Frontend":
                    return ContextCompat.getColor(context, R.color.tagFrontend);
                case "Backend":
                    return ContextCompat.getColor(context, R.color.tagBackend);
                case "Fullstack":
                    return ContextCompat.getColor(context, R.color.tagFullstack);
                case "DevOps":
                    return ContextCompat.getColor(context, R.color.tagDevOps);
                case "Designer":
                    return ContextCompat.getColor(context, R.color.tagDesigner);
                default:
                    return ContextCompat.getColor(context, R.color.colorPrimary);
            }
        }
    }
}
