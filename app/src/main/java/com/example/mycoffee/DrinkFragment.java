package com.example.mycoffee;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class DrinkFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_drink, container, false);
    }
    TextView tvDrinkName, tvDrinkPrice, tvDrinkCalories, tvDrinkTime;
    Button btnOrder;
    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViews(view);

        Bundle args = getArguments();
        tvDrinkName.setText(args.getString("name"));
        tvDrinkPrice.setText("Price: " + args.getInt("price") + " NIS");
        tvDrinkCalories.setText("Calories: " + args.getInt("calories"));
        tvDrinkTime.setText("Prep time: " + args.getInt("minutes") + " min");

        String name = args.getString("name");
        btnOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(requireContext(), "Order received: " + name, Toast.LENGTH_SHORT).show();
            }
        });
    }

    void initViews(View view) {
        tvDrinkName = view.findViewById(R.id.tvDrinkName);
        tvDrinkPrice = view.findViewById(R.id.tvDrinkPrice);
        tvDrinkCalories = view.findViewById(R.id.tvDrinkCalories);
        tvDrinkTime = view.findViewById(R.id.tvDrinkTime);
        btnOrder = view.findViewById(R.id.btnOrder);
    }
}