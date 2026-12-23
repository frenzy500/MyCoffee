package com.example.mycoffee;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button btnEspresso;
    Button btnLatte;
    Button btnCocoa;
    Button btnTea;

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
        initViews();
        Drink espresso = new Drink("Espresso", 9, 5, 1);
        Drink latte = new Drink("Latte", 14, 190, 3);
        Drink cocoa = new Drink("Hot Chocolate", 13, 230, 3);
        Drink tea = new Drink("Tea", 8, 2, 4);

        btnEspresso.setOnClickListener(v -> Toast.makeText(this, "Ordered: " + espresso.getName(), Toast.LENGTH_SHORT).show());
        btnLatte.setOnClickListener(v -> Toast.makeText(this, "Ordered: " + latte.getName(), Toast.LENGTH_SHORT).show());
        btnCocoa.setOnClickListener(v -> Toast.makeText(this, "Ordered: " + cocoa.getName(), Toast.LENGTH_SHORT).show());
        btnTea.setOnClickListener(v -> Toast.makeText(this, "Ordered: " + tea.getName(), Toast.LENGTH_SHORT).show());

    }
    public void initViews()
    {
        btnLatte = findViewById(R.id.btnLatte);
        btnEspresso = findViewById(R.id.btnEspresso);
        btnCocoa = findViewById(R.id.btnCocoa);
        btnTea = findViewById(R.id.btnTea);
    }
}