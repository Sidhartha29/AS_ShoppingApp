package com.example.shoppingapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.bumptech.glide.Glide;
import com.example.shoppingapplication.databinding.FragmentProductDetailBinding;
import com.google.android.material.snackbar.Snackbar;

public class ProductDetailFragment extends Fragment {

    private FragmentProductDetailBinding binding;
    private Product product;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentProductDetailBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            product = (Product) getArguments().getSerializable("product");
            if (product != null) {
                binding.productName.setText(product.getName());
                binding.productPrice.setText(product.getPrice());
                binding.productDescription.setText(product.getDescription());
                Glide.with(this).load(product.getImageUrl()).into(binding.productImage);
            }
        }

        binding.buttonBuyNow.setOnClickListener(v -> {
            NavHostFragment.findNavController(this)
                    .navigate(R.id.action_ProductDetailFragment_to_PaymentFragment);
        });

        binding.buttonAddToCart.setOnClickListener(v -> {
            CartManager.addItem(product);
            Snackbar.make(binding.getRoot(), product.getName() + " added to cart", Snackbar.LENGTH_LONG)
                    .setAction("View Cart", v1 -> {
                        NavHostFragment.findNavController(this)
                                .navigate(R.id.action_ProductDetailFragment_to_SecondFragment);
                    })
                    .show();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}