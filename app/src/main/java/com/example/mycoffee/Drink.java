package com.example.mycoffee;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class Drink {
    private String name;
    private int price;
    private int calories;
    private int minutes;

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getCalories() {
        return calories;
    }

    public int getMinutes() {
        return minutes;
    }

    public Drink(String name, int price, int calories, int minutes)
    {
        this.name = name;
        this.price = price;
        this.calories = calories;
        this.minutes = minutes;
    }

}
