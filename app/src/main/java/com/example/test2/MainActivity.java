package com.example.test2;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.example.test2.model.Drink;
import com.example.test2.model.DrinksResponse;
import com.example.test2.network.ApiService;
import com.example.test2.network.RetrofitClient;
import com.example.test2.ui.DrinksAdapter;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private DrinksAdapter adapter;
    private RecyclerView rvDrinks;
    private static final String TAG = "COFFEE_APP";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvDrinks = findViewById(R.id.rvDrinks);
        adapter = new DrinksAdapter();
        rvDrinks.setAdapter(adapter);

        // Вызовы API
        fetchAllDrinks();      // 1. Получить список
        fetchDrinkById(3);     // 2. Получить напиток по ID
        createNewDrink();      // 3. Создать напиток
    }


    private void fetchAllDrinks() {
        ApiService api = RetrofitClient.getClient().create(ApiService.class);
        api.getDrinks().enqueue(new Callback<DrinksResponse>() {
            @Override
            public void onResponse(Call<DrinksResponse> call, Response<DrinksResponse> response) {
                if (response.isSuccessful() && response.body() != null) {

                    List<Drink> list = response.body().getDrinks();
                    adapter.setItems(list);

                    Log.d(TAG, "=== СПИСОК НАПИТКОВ ===");
                    for (Drink d : list) {
                        Log.d(TAG,
                                "ID: " + d.getId() +
                                        " | Name: " + d.getName() +
                                        " | Strength: " + d.getStrength() +
                                        " | Description: " + d.getDescription()
                        );
                    }
                    Log.d(TAG, "=== КОНЕЦ СПИСКА ===");
                } else {
                    Toast.makeText(MainActivity.this, "Ошибка загрузки списка", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<DrinksResponse> call, Throwable t) {
                Log.e(TAG, "Ошибка сети GET /drinks: " + t.getMessage());
            }
        });
    }


    private void fetchDrinkById(int id) {
        ApiService api = RetrofitClient.getClient().create(ApiService.class);
        api.getDrink(id).enqueue(new Callback<Drink>() {
            @Override
            public void onResponse(Call<Drink> call, Response<Drink> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Drink d = response.body();
                    Log.d(TAG, "Напиток по ID " + id +
                            ": " + d.getName() +
                            " (" + d.getStrength() + "), " + d.getDescription());
                } else {
                    Log.w(TAG, "Напиток с ID " + id + " не найден");
                }
            }

            @Override
            public void onFailure(Call<Drink> call, Throwable t) {
                Log.e(TAG, "Ошибка сети GET /drinks/{id}: " + t.getMessage());
            }
        });
    }

    private void createNewDrink() {
        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        Drink drink = new Drink(
                0,
                "Фраппучино",
                "Холодный кофе с молоком, льдом и сиропом.",
                "низкая"
        );

        api.createDrink(drink).enqueue(new Callback<Drink>() {
            @Override
            public void onResponse(Call<Drink> call, Response<Drink> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Drink created = response.body();
                    Log.d(TAG, "Напиток создан: " +
                            created.getName() + " (ID: " + created.getId() + ")");
                } else {
                    Log.w(TAG, "POST: сервер вернул пустой ответ");
                }
            }

            @Override
            public void onFailure(Call<Drink> call, Throwable t) {
                Log.e(TAG, "Ошибка POST /drinks: " + t.getMessage());
            }
        });
    }
}