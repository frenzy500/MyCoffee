package com.example.mycoffee;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

public class MenuFragment extends Fragment {

    public interface OnDrinkChosenListener {
        void onDrinkChosen(String name, int price);
    }

    OnDrinkChosenListener listener;
    Button btnEspresso, btnLatte, btnCocoa, btnTea;

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        listener = (OnDrinkChosenListener) context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_menu, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViews(view);

        btnEspresso.setOnClickListener(v -> listener.onDrinkChosen("Espresso", 9));
        btnLatte.setOnClickListener(v -> listener.onDrinkChosen("Latte", 14));
        btnCocoa.setOnClickListener(v -> listener.onDrinkChosen("Cocoa", 13));
        btnTea.setOnClickListener(v -> listener.onDrinkChosen("Tea", 8));
    }

    void initViews(View view) {
        btnEspresso = view.findViewById(R.id.btnEspresso);
        btnLatte = view.findViewById(R.id.btnLatte);
        btnCocoa = view.findViewById(R.id.btnCocoa);
        btnTea = view.findViewById(R.id.btnTea);
    }
}
