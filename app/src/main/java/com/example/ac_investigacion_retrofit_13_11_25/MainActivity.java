package com.example.ac_investigacion_retrofit_13_11_25;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    EditText edtBuscarCiudad, edtCiudad, edtTemp, edtWind, edtDesc;
    Button btnBuscar, btnGuardar, btnActualizar;
    RecyclerView recycler;

    DBHelper db;
    WeatherApi api;

    int idEditando = 0; // 0 → nuevo, otro → editar

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DBHelper(this);
        api = RetrofitClient.getClient().create(WeatherApi.class);

        edtBuscarCiudad = findViewById(R.id.edtBuscarCiudad);
        edtCiudad = findViewById(R.id.edtCiudad);
        edtTemp = findViewById(R.id.edtTemp);
        edtWind = findViewById(R.id.edtWind);
        edtDesc = findViewById(R.id.edtDesc);

        btnBuscar = findViewById(R.id.btnBuscar);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnActualizar = findViewById(R.id.btnActualizar);

        recycler = findViewById(R.id.recyclerClima);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        cargarLista();

        // BOTÓN BUSCAR API
        btnBuscar.setOnClickListener(v -> {
            String city = edtBuscarCiudad.getText().toString().trim();
            if (city.isEmpty()) {
                Toast.makeText(this, "Ingrese ciudad", Toast.LENGTH_SHORT).show();
                return;
            }

            api.getWeather(city).enqueue(new Callback<WeatherResponse>() {
                @Override
                public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {

                    if (!response.isSuccessful()) {
                        Toast.makeText(MainActivity.this, "Error en API", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    WeatherResponse w = response.body();

                    edtCiudad.setText(city);
                    edtTemp.setText(w.getTemperature());
                    edtWind.setText(w.getWind());
                    edtDesc.setText(w.getDescription());

                    idEditando = 0;
                }

                @Override
                public void onFailure(Call<WeatherResponse> call, Throwable t) {
                    Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        });

        // GUARDAR NUEVO
        btnGuardar.setOnClickListener(v -> {

            long id = db.insertarClima(
                    edtCiudad.getText().toString(),
                    edtTemp.getText().toString(),
                    edtWind.getText().toString(),
                    edtDesc.getText().toString()
            );

            Toast.makeText(this, "Guardado", Toast.LENGTH_SHORT).show();
            cargarLista();
        });

        // ACTUALIZAR
        btnActualizar.setOnClickListener(v -> {
            if (idEditando == 0) {
                Toast.makeText(this, "Seleccione un registro", Toast.LENGTH_SHORT).show();
                return;
            }

            db.actualizarClima(idEditando,
                    edtCiudad.getText().toString(),
                    edtTemp.getText().toString(),
                    edtWind.getText().toString(),
                    edtDesc.getText().toString()
            );

            Toast.makeText(this, "Actualizado", Toast.LENGTH_SHORT).show();
            idEditando = 0;
            cargarLista();
        });
    }

    void cargarLista() {
        ArrayList<Clima> lista = db.obtenerClimas();

        ClimaAdapter adapter = new ClimaAdapter(lista, clima -> {
            idEditando = clima.getId();
            edtCiudad.setText(clima.getCiudad());
            edtTemp.setText(clima.getTemperature());
            edtWind.setText(clima.getWind());
            edtDesc.setText(clima.getDescription());
        });

        recycler.setAdapter(adapter);
    }
}
