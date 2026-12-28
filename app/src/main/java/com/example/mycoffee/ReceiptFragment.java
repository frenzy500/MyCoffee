package com.example.mycoffee;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class ReceiptFragment extends Fragment {

    TextView tvReceiptItems;
    TextView tvReceiptTotal;
    int total = 0;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_receipt, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViews(view);
        tvReceiptTotal.setText("Total: " + total + " NIS");
    }

    void initViews(View view) {
        tvReceiptItems = view.findViewById(R.id.tvReceiptItems);
        tvReceiptTotal = view.findViewById(R.id.tvReceiptTotal);
    }

    public void addItem(String name, int price) {
        tvReceiptItems.append(name + " " + price + " NIS\n");
        total += price;
        tvReceiptTotal.setText("Total: " + total + " NIS");
    }
}
