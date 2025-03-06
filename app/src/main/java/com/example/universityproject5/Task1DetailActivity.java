package com.example.universityproject5;

import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Task1DetailActivity extends AppCompatActivity {

    private ArrayList<String> items;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_task1_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String category = getIntent().getStringExtra("category");
        ListView itemList = findViewById(R.id.item_list);
        Button addButton = findViewById(R.id.add_button);

        items = new ArrayList<>();
        if ("Яблоки".equals(category)) {
            items.add("Голден");
            items.add("Гала");
            items.add("Черный принц");
        } else if ("Бананы".equals(category)) {
            items.add("Зеленый");
            items.add("Нендрум");
            items.add("Пуван");
        } else if ("Апельсины".equals(category)) {
            items.add("Обыкновенные");
            items.add("Бергамотный");
            items.add("Кровавый");
        } else {
            items.add("Неизвестная категория");
        }

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        itemList.setAdapter(adapter);

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                items.add("Новый элемент");
                adapter.notifyDataSetChanged();
            }
        });

        itemList.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                items.remove(position);
                adapter.notifyDataSetChanged();
                return true;
            }
        });
    }
}