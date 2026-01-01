package com.techhivestudio.app.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.techhivestudio.app.databinding.ActivityEngineerDetailBinding;

public class EngineerDetailActivity extends AppCompatActivity {

    private ActivityEngineerDetailBinding binding;

    public static final String EXTRA_ENGINEER_NAME = "engineer_name";
    public static final String EXTRA_ENGINEER_ROLE = "engineer_role";
    public static final String EXTRA_ENGINEER_BIO = "engineer_bio";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityEngineerDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        String name = getIntent().getStringExtra(EXTRA_ENGINEER_NAME);
        String role = getIntent().getStringExtra(EXTRA_ENGINEER_ROLE);
        String bio = getIntent().getStringExtra(EXTRA_ENGINEER_BIO);

        binding.textDetailName.setText(name);
        binding.textDetailRole.setText(role);
        binding.textDetailBio.setText(bio);

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
