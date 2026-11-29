
package com.example.shopeasy.ui.category;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.shopeasy.R;

public class CategoryFragment extends Fragment {

    public CategoryFragment() {
        super(R.layout.fragment_category);
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState
    ) {
        super.onViewCreated(view, savedInstanceState);

        // TODO Phase 3:
        // Initialize CategoryViewModel
        // Observe categories
        // Display category list
    }
}
