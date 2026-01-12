package com.example.ejercicioevaluableuf2dam;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class StartActivity extends AppCompatActivity {

    protected ListView lista1;
    protected TextView texto1;
    protected ArrayList<String> audios;
    GestorBaseDatos db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);

        db = new GestorBaseDatos(this);

        texto1 = (TextView)findViewById(R.id.text_main);
        lista1 = findViewById(R.id.lista_main);

        audios = db.getAllAudios();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, audios);
        lista1.setAdapter(adapter);

        lista1.setOnItemClickListener((adapterView, view, i, l) -> {
            String item = audios.get(i);
            int id = Integer.parseInt(item.split("\\.")[0]);
            Intent intent = new Intent(StartActivity.this, ReproductorActivity.class);
            intent.putExtra("id_audio", id);
            startActivity(intent);
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_add) {
            startActivity(new Intent(this, CrearActivity.class));
        } else if (item.getItemId() == R.id.menu_exit) {
            System.exit(0);
        }
        return super.onOptionsItemSelected(item);
    }
}
