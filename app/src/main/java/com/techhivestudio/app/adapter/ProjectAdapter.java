package com.techhivestudio.app.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.techhivestudio.app.R;
import com.techhivestudio.app.model.Project;

import java.util.List;

/**
 * Adapter for displaying project/portfolio cards.
 */
public class ProjectAdapter extends RecyclerView.Adapter<ProjectAdapter.ProjectViewHolder> {

    private List<Project> projects;

    public ProjectAdapter(List<Project> projects) {
        this.projects = projects;
    }

    @NonNull
    @Override
    public ProjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_project, parent, false);
        return new ProjectViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProjectViewHolder holder, int position) {
        Project project = projects.get(position);
        holder.bind(project);
    }

    @Override
    public int getItemCount() {
        return projects != null ? projects.size() : 0;
    }

    public void updateProjects(List<Project> newProjects) {
        this.projects = newProjects;
        notifyDataSetChanged();
    }

    static class ProjectViewHolder extends RecyclerView.ViewHolder {
        private final TextView nameView;
        private final TextView categoryView;
        private final TextView descriptionView;
        private final TextView problemView;
        private final TextView solutionView;
        private final TextView outcomeView;
        private final ChipGroup techStackGroup;

        ProjectViewHolder(@NonNull View itemView) {
            super(itemView);
            nameView = itemView.findViewById(R.id.project_name);
            categoryView = itemView.findViewById(R.id.project_category);
            descriptionView = itemView.findViewById(R.id.project_description);
            problemView = itemView.findViewById(R.id.project_problem);
            solutionView = itemView.findViewById(R.id.project_solution);
            outcomeView = itemView.findViewById(R.id.project_outcome);
            techStackGroup = itemView.findViewById(R.id.tech_stack_chip_group);
        }

        void bind(Project project) {
            Context context = itemView.getContext();

            nameView.setText(project.getName());
            categoryView.setText(project.getCategory());
            descriptionView.setText(project.getDescription());
            problemView.setText(project.getProblem());
            solutionView.setText(project.getSolution());
            outcomeView.setText(project.getOutcome());

            // Add tech stack chips
            techStackGroup.removeAllViews();
            List<String> techStack = project.getTechStack();
            if (techStack != null) {
                for (String tech : techStack) {
                    Chip chip = new Chip(context);
                    chip.setText(tech);
                    chip.setTextSize(10);
                    chip.setChipMinHeight(24);
                    chip.setChipBackgroundColorResource(R.color.chipBackground);
                    chip.setTextColor(ContextCompat.getColor(context, R.color.textSecondary));
                    chip.setClickable(false);
                    techStackGroup.addView(chip);
                }
            }
        }
    }
}
