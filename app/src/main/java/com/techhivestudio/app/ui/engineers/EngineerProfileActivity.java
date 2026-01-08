package com.techhivestudio.app.ui.engineers;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.techhivestudio.app.R;
import com.techhivestudio.app.data.DataRepository;
import com.techhivestudio.app.model.Engineer;

import java.util.List;

/**
 * Activity displaying full engineer profile with bio, skills, and project
 * contributions.
 */
public class EngineerProfileActivity extends AppCompatActivity {

    public static final String EXTRA_ENGINEER_ID = "extra_engineer_id";

    private ImageView profileImage;
    private TextView profileName;
    private TextView profileRole;
    private TextView profileCategory;
    private TextView profileBio;
    private ChipGroup skillsChipGroup;
    private LinearLayout projectsContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_engineer_profile);

        setupViews();
        loadEngineerData();
    }

    private void setupViews() {
        profileImage = findViewById(R.id.profile_image);
        profileName = findViewById(R.id.profile_name);
        profileRole = findViewById(R.id.profile_role);
        profileCategory = findViewById(R.id.profile_category);
        profileBio = findViewById(R.id.profile_bio);
        skillsChipGroup = findViewById(R.id.skills_chip_group);
        projectsContainer = findViewById(R.id.projects_container);

        ImageView btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());
    }

    private void loadEngineerData() {
        int engineerId = getIntent().getIntExtra(EXTRA_ENGINEER_ID, -1);
        if (engineerId == -1) {
            finish();
            return;
        }

        Engineer engineer = DataRepository.getInstance().getEngineerById(engineerId);
        if (engineer == null) {
            finish();
            return;
        }

        displayEngineerProfile(engineer);
    }

    private void displayEngineerProfile(Engineer engineer) {
        profileName.setText(engineer.getName());
        profileRole.setText(engineer.getRole());
        profileCategory.setText(engineer.getCategory());
        profileBio.setText(engineer.getBio());

        // Set category badge color
        int badgeColor = getCategoryColor(engineer.getCategory());
        profileCategory.setBackgroundTintList(ColorStateList.valueOf(badgeColor));

        // Placeholder image
        profileImage.setImageResource(R.drawable.bg_circle);

        // Add skill chips
        List<String> skills = engineer.getSkills();
        if (skills != null) {
            for (String skill : skills) {
                Chip chip = new Chip(this);
                chip.setText(skill);
                chip.setChipBackgroundColorResource(R.color.chipBackground);
                chip.setTextColor(ContextCompat.getColor(this, R.color.textSecondary));
                chip.setClickable(false);
                skillsChipGroup.addView(chip);
            }
        }

        // Add project contributions
        List<String> projects = engineer.getProjectContributions();
        if (projects != null) {
            for (String project : projects) {
                TextView projectView = new TextView(this);
                projectView.setText("• " + project);
                projectView.setTextColor(ContextCompat.getColor(this, R.color.textSecondary));
                projectView.setPadding(0, 8, 0, 8);
                projectsContainer.addView(projectView);
            }
        }
    }

    private int getCategoryColor(String category) {
        switch (category) {
            case "Frontend":
                return ContextCompat.getColor(this, R.color.tagFrontend);
            case "Backend":
                return ContextCompat.getColor(this, R.color.tagBackend);
            case "Fullstack":
                return ContextCompat.getColor(this, R.color.tagFullstack);
            case "DevOps":
                return ContextCompat.getColor(this, R.color.tagDevOps);
            case "Designer":
                return ContextCompat.getColor(this, R.color.tagDesigner);
            default:
                return ContextCompat.getColor(this, R.color.colorPrimary);
        }
    }
}
