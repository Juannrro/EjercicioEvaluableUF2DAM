package com.example.ejercicioevaluableuf2dam;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CrearActivity extends AppCompatActivity {

    protected TextView titulo1;
    protected TextView titulo2;
    protected TextView titulo3;
    protected EditText cajaTitulo;
    protected EditText cajaUrl;
    protected Button botonCrear;
    protected GestorBaseDatos db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crear);

        //Asignacion de las variables
        titulo1 = (TextView)findViewById(R.id.texto1_crear);
        titulo2 = (TextView)findViewById(R.id.textoTitulo_crear);
        titulo3 = (TextView)findViewById(R.id.textoUrl_crear);
        cajaTitulo = (EditText)findViewById(R.id.cajaTitulo_crear);
        cajaUrl = (EditText)findViewById(R.id.cajaUrl_crear);
        botonCrear = (Button) findViewById(R.id.botonCrear_crear);

        //Inicializamos la base datos
        db = new GestorBaseDatos(this);


        //Hacemos que al crear el audio lo meta en la base datos
        botonCrear.setOnClickListener(v -> {
            String titulo = cajaTitulo.getText().toString().trim();
            String url = cajaUrl.getText().toString().trim();

            if (titulo.isEmpty() || url.isEmpty()) {
                Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
            } else {
                db.insertarAudio(titulo, url);
                Toast.makeText(this, "Audio guardado correctamente", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, StartActivity.class));
                finish();
            }
        });
    }
}
