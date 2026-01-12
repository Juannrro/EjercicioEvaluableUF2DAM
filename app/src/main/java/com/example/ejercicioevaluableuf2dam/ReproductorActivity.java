package com.example.ejercicioevaluableuf2dam;

import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;
import java.util.ArrayList;

public class ReproductorActivity extends AppCompatActivity {

    protected TextView texto1, textoTitulo, textoUrl;
    protected Button botonVolver;
    protected ImageButton imBotonPause;
    protected ImageButton imBotonPlay;
    protected ImageButton imBottonStop;
    protected MediaPlayer mediaPlayer;
    protected GestorBaseDatos db;
    protected int idAudio;
    protected int milisegundo;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reproductor);

        //Inicializamos la variable de la base de datos
        db = new GestorBaseDatos(this);

        //Asignacion de las variables
        texto1 = (TextView) findViewById(R.id.texto1_reproducir);
        textoTitulo = (TextView) findViewById(R.id.textoTitulo_crear);
        textoUrl = (TextView) findViewById(R.id.textoUrl_reproducir);
        botonVolver = (Button) findViewById(R.id.botonVolver_reproducir);
        imBotonPause = (ImageButton) findViewById(R.id.imgBotonPause_reproducir);
        imBotonPlay = (ImageButton) findViewById(R.id.imBotonPlay_reproducir);
        imBottonStop = (ImageButton) findViewById(R.id.imBotonStop_reproducir);

        //Hacemos que los botones de pausa y stop no sean visibles porque no esta sonando el audio
        imBotonPause.setVisibility(View.INVISIBLE);
        imBottonStop.setVisibility(View.INVISIBLE);

        //Buscaremos los datos y llamamos a la variable
        idAudio = getIntent().getIntExtra("id_audio", -1);
        ArrayList<String> audio = db.getAudio(idAudio);

        if (!audio.isEmpty()) {
            textoTitulo.setText(audio.get(1));
            textoUrl.setText(audio.get(2));
        }

        imBotonPlay.setVisibility(View.VISIBLE);

        imBotonPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //PLAY
                if(milisegundo > 0){
                    //Para seguir reproduciendo donde se paro
                    mediaPlayer.start();

                } else if (milisegundo < 0) {
                    try {
                        mediaPlayer.prepare();
                        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                            @Override
                            public void onPrepared(MediaPlayer mp) {
                                mp.start();
                            }
                        });

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }





            } else{

                    try {
                        if (mediaPlayer == null) {
                            mediaPlayer = new MediaPlayer();

                            //Obtenemos la url de la pista de audio Online
                            mediaPlayer.setDataSource(audio.get(2));
                            mediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);

                            //Haremos un buffed para que cargue la cancion antes de poder reproducirse para no se vaya cortando
                            mediaPlayer.prepareAsync();
                        }

                        //Y cuando se llene pues hara que se reproduzca
                        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                            @Override
                            public void onPrepared(MediaPlayer mp) {
                                mediaPlayer.start();
                            }
                        });
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }


                }

                imBotonPause.setVisibility(View.VISIBLE);
                imBottonStop.setVisibility(View.VISIBLE);
            }
        });

        imBotonPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                milisegundo = mediaPlayer.getCurrentPosition();
                mediaPlayer.pause();
                imBottonStop.setVisibility(View.VISIBLE);
                imBotonPause.setVisibility(View.INVISIBLE);
            }
        });

        imBottonStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                milisegundo = -1;
                mediaPlayer.stop();
                imBottonStop.setVisibility(View.INVISIBLE);
                imBotonPause.setVisibility(View.INVISIBLE);

            }
        });


        botonVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ReproductorActivity.this, StartActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
