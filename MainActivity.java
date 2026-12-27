package com.example.rs_ass2_mob1_android;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private final List<AndroidVersion> versionList = new ArrayList<>();
    private AndroidVersionAdapter adapter;
    private boolean isAlphabeticalSort = true; // Tracks current sort mode (true = A-Z, false = Version Descending)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Populate data entries
        populateAndroidVersions();

        // 2. Set up RecyclerView with vertical LinearLayoutManager
        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));

        // Initial sort: Alphabetical by code name (A -> Z)
        sortAlphabetically();

        adapter = new AndroidVersionAdapter(versionList, (item, view) -> {
            String message = "You selected: " + item.getCodeName() + " (" + item.getVersion() + ")";
            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
        });
        recyclerView.setAdapter(adapter);

        // 3. Set up Sort Button toggle
        MaterialButton btnSort = findViewById(R.id.btn_sort);
        updateSortButtonText(btnSort);

        btnSort.setOnClickListener(v -> {
            isAlphabeticalSort = !isAlphabeticalSort;
            if (isAlphabeticalSort) {
                sortAlphabetically();
            } else {
                sortByVersionDescending();
            }
            updateSortButtonText(btnSort);
            adapter.notifyItemRangeChanged(0, versionList.size());
        });
    }

    private void populateAndroidVersions() {
        versionList.clear();
        versionList.add(new AndroidVersion(R.drawable.ic_donut, "Donut", "1.6"));
        versionList.add(new AndroidVersion(R.drawable.ic_eclair, "Éclair", "2.0-2.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_froyo, "Froyo", "2.2-2.2.3"));
        versionList.add(new AndroidVersion(R.drawable.ic_gingerbread, "Gingerbread", "2.3-2.3.7"));
        versionList.add(new AndroidVersion(R.drawable.ic_honeycomb, "Honeycomb", "3.0-3.2.6"));
        versionList.add(new AndroidVersion(R.drawable.ic_ice_cream_sandwich, "Ice Cream Sandwich", "4.0-4.0.4"));
        versionList.add(new AndroidVersion(R.drawable.ic_jelly_bean, "Jelly Bean", "4.1-4.3.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_kitkat, "KitKat", "4.4-4.4.4"));
        versionList.add(new AndroidVersion(R.drawable.ic_lollipop, "Lollipop", "5.0-5.1.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_marshmallow, "Marshmallow", "6.0-6.0.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_nougat, "Nougat", "7.0-7.1.2"));
        versionList.add(new AndroidVersion(R.drawable.ic_oreo, "Oreo", "8.0-8.1"));
    }

    private void sortAlphabetically() {
        Collator collator = Collator.getInstance(Locale.ENGLISH);
        collator.setStrength(Collator.PRIMARY);
        versionList.sort((a, b) -> collator.compare(a.getCodeName(), b.getCodeName()));
    }

    private void sortByVersionDescending() {
        versionList.sort((a, b) -> Double.compare(b.getPrimaryNumericVersion(), a.getPrimaryNumericVersion()));
    }

    private void updateSortButtonText(MaterialButton btnSort) {
        if (isAlphabeticalSort) {
            btnSort.setText(R.string.sort_alphabetical);
        } else {
            btnSort.setText(R.string.sort_version);
        }
    }

    // ------------------------------------------------------------------------
    // Static Model Class: AndroidVersion
    // ------------------------------------------------------------------------
    public static class AndroidVersion {
        private final int imageResId;
        private final String codeName;
        private final String version;

        public AndroidVersion(int imageResId, String codeName, String version) {
            this.imageResId = imageResId;
            this.codeName = codeName;
            this.version = version;
        }

        public int getImageResId() {
            return imageResId;
        }

        public String getCodeName() {
            return codeName;
        }

        public String getVersion() {
            return version;
        }

        /**
         * Extracts the leading/primary numeric version for numerical descending sorting.
         * For example, "8.0-8.1" returns 8.0, and "2.0-2.1" returns 2.0.
         */
        public double getPrimaryNumericVersion() {
            if (version == null || version.isEmpty()) {
                return 0.0;
            }
            String primaryPart = version.split("-")[0].trim();
            try {
                return Double.parseDouble(primaryPart);
            } catch (NumberFormatException e) {
                return 0.0;
            }
        }
    }

    // ------------------------------------------------------------------------
    // Static RecyclerView Adapter: AndroidVersionAdapter
    // ------------------------------------------------------------------------
    public static class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

        public interface OnItemClickListener {
            void onItemClick(AndroidVersion item, View view);
        }

        private final List<AndroidVersion> versionList;
        private final OnItemClickListener listener;

        public AndroidVersionAdapter(List<AndroidVersion> versionList, OnItemClickListener listener) {
            this.versionList = versionList;
            this.listener = listener;
        }

        @NonNull
        @Override
        public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_android_version, parent, false);
            return new VersionViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
            AndroidVersion item = versionList.get(position);
            holder.bind(item, listener, position);
        }

        @Override
        public int getItemCount() {
            return versionList.size();
        }

        public static class VersionViewHolder extends RecyclerView.ViewHolder {
            private final CardView cardView;
            private final ImageView imgLogo;
            private final TextView tvCodeName;
            private final TextView tvVersion;

            public VersionViewHolder(@NonNull View itemView) {
                super(itemView);
                cardView = (CardView) itemView;
                imgLogo = itemView.findViewById(R.id.img_logo);
                tvCodeName = itemView.findViewById(R.id.tv_code_name);
                tvVersion = itemView.findViewById(R.id.tv_version);
            }

            public void bind(AndroidVersion item, OnItemClickListener listener, int position) {
                imgLogo.setImageResource(item.getImageResId());
                tvCodeName.setText(item.getCodeName());
                tvVersion.setText(item.getVersion());

                // Alternate background colors between even and odd rows using theme-aware colors
                int evenColor = ContextCompat.getColor(cardView.getContext(), R.color.card_even);
                int oddColor = ContextCompat.getColor(cardView.getContext(), R.color.card_odd);

                if (position % 2 == 0) {
                    cardView.setCardBackgroundColor(evenColor);
                } else {
                    cardView.setCardBackgroundColor(oddColor);
                }

                itemView.setOnClickListener(v -> {
                    if (listener != null) {
                        listener.onItemClick(item, v);
                    }
                });
            }
        }
    }
}
