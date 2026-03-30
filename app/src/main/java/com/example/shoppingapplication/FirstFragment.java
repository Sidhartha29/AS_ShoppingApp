package com.example.shoppingapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.example.shoppingapplication.databinding.FragmentFirstBinding;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

public class FirstFragment extends Fragment {

    private FragmentFirstBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentFirstBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        List<Product> productList = new ArrayList<>();
        productList.add(new Product("Headphones", "₹15,999", "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500", "High-fidelity sound with noise cancellation."));
        productList.add(new Product("Smart Watch", "₹19,999", "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500", "Track your fitness and stay connected."));
        productList.add(new Product("Speaker", "₹6,399", "https://images.unsplash.com/photo-1589003020613-46645fddf574?w=500", "Powerful bass in a compact design."));
        productList.add(new Product("Compass", "₹3,999", "https://images.unsplash.com/photo-1516339901601-2e1b62dc0c45?w=500", "Classic navigation tool for explorers."));
        productList.add(new Product("Laptop", "₹54,999", "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=500", "High performance for work and play."));
        productList.add(new Product("Tablet", "₹29,999", "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=500", "Your portable entertainment hub."));
        productList.add(new Product("Smartphone", "₹44,999", "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=500", "Latest features with a stunning display."));
        productList.add(new Product("Camera", "₹34,999", "https://images.unsplash.com/photo-1516035069371-29a1b244cc32?w=500", "Capture life's best moments."));

        ProductAdapter adapter = new ProductAdapter(productList, new ProductAdapter.OnProductClickListener() {
            @Override
            public void onProductClick(Product product) {
                Bundle bundle = new Bundle();
                bundle.putSerializable("product", product);
                NavHostFragment.findNavController(FirstFragment.this)
                        .navigate(R.id.action_FirstFragment_to_ProductDetailFragment, bundle);
            }

            @Override
            public void onAddToCartClick(Product product, View anchor) {
                showCartMenu(anchor, product);
            }
        });
        binding.recyclerviewProducts.setAdapter(adapter);
    }

    private void showCartMenu(View anchor, Product product) {
        PopupMenu popup = new PopupMenu(requireContext(), anchor);
        popup.getMenuInflater().inflate(R.menu.menu_cart_options, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.action_view_cart) {
                NavHostFragment.findNavController(FirstFragment.this)
                        .navigate(R.id.action_FirstFragment_to_SecondFragment);
                return true;
            } else if (id == R.id.action_continue_shopping) {
                CartManager.addItem(product);
                Snackbar.make(binding.getRoot(), product.getName() + " added to cart", Snackbar.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.action_checkout) {
                CartManager.addItem(product);
                NavHostFragment.findNavController(FirstFragment.this)
                        .navigate(R.id.action_FirstFragment_to_SecondFragment);
                return true;
            }
            return false;
        });
        popup.show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}