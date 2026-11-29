
package com.example.shopeasy.ui.cart;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.shopeasy.R;

public class CartFragment extends Fragment {

    public CartFragment() {
        super(R.layout.fragment_cart);
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState
    ) {
        super.onViewCreated(view, savedInstanceState);

        // TODO Phase 4:
        // Initialize CartViewModel
        // Observe cart items
        // Calculate cart total
    }
}
