package com.example.prueba.actividades;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.prueba.R;
import com.example.prueba.databases.DBHelper;
import com.example.prueba.modelos.Perfil;

import java.util.ArrayList;

public class ListaPerfilesActivity extends AppCompatActivity {

    RecyclerView rv;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_perfiles);

        //Conecta el RecyclerView del XML y lo enlanza a la variable
        rv = findViewById(R.id.recycler);

        //Mostrar uno abajo del otro
        rv.setLayoutManager(new LinearLayoutManager(this));

        db = new DBHelper(this);

        ArrayList<Perfil> lista = db.obtenerPerfiles();

        //Creo el Adapter y le paso la lista
        PerfilesAdapter adapter = new PerfilesAdapter(lista, this);

        //Conecto el Adapter al RecyclerView para que se empiecen a mostrar los perfiles
        rv.setAdapter(adapter);
    }
}
