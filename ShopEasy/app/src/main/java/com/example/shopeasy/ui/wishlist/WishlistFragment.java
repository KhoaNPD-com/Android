
package com.example.shopeasy.ui.wishlist;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.shopeasy.R;

public class WishlistFragment extends Fragment {

    public WishlistFragment() {
        super(R.layout.fragment_wishlist);
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState
    ) {
        super.onViewCreated(view, savedInstanceState);

        // TODO Phase 4:
        // Initialize WishlistViewModel
        // Observe favorite products
    }
}
