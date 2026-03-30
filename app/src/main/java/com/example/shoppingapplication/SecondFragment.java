package com.example.shoppingapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.example.shoppingapplication.databinding.FragmentSecondBinding;

public class SecondFragment extends Fragment {

    private FragmentSecondBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSecondBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (CartManager.getCount() == 0) {
            binding.textviewEmptyCart.setVisibility(View.VISIBLE);
            binding.recyclerviewCart.setVisibility(View.GONE);
            binding.buttonCheckout.setEnabled(false);
        } else {
            binding.textviewEmptyCart.setVisibility(View.GONE);
            binding.recyclerviewCart.setVisibility(View.VISIBLE);
            binding.buttonCheckout.setEnabled(true);
            CartAdapter adapter = new CartAdapter(CartManager.getItems());
            binding.recyclerviewCart.setAdapter(adapter);
        }

        binding.buttonCheckout.setOnClickListener(v -> {
            NavHostFragment.findNavController(this)
                    .navigate(R.id.action_SecondFragment_to_PaymentFragment);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}