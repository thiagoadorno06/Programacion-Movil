package com.example.prueba.actividades;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.prueba.R;
import com.example.prueba.databases.DBHelper;
import com.example.prueba.modelos.Perfil;

import java.util.ArrayList;

public class PerfilesAdapter extends RecyclerView.Adapter<PerfilesAdapter.ViewHolder> {

    private ArrayList<Perfil> lista;
    private Context ctx;

    public PerfilesAdapter(ArrayList<Perfil> lista, Context ctx) {
        this.lista = lista;
        this.ctx = ctx;
    }

    @Override
    public int getItemCount() {

        return lista.size();
    }


    @Override
    public ViewHolder onCreateViewHolder( ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_perfil, parent, false);
        return new ViewHolder(view);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtApellido, txtEdad;
        Button btnEliminar;

        public ViewHolder( View itemView) {
            super(itemView);

            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtApellido = itemView.findViewById(R.id.txtApellido);
            txtEdad = itemView.findViewById(R.id.txtEdad);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }

    @Override
    public void onBindViewHolder( ViewHolder holder, int position) {
        Perfil p = lista.get(position);
        holder.txtNombre.setText(p.getNombre());
        holder.txtApellido.setText(p.getApellido());
        holder.txtEdad.setText(String.valueOf(p.getEdad()));
        holder.btnEliminar.setOnClickListener(v -> {
            DBHelper db = new DBHelper(ctx);

            boolean eliminado = db.eliminarPerfil(p.getId());

            if (eliminado) {
                lista.remove(position);
                notifyItemRemoved(position);
            }
        });


    }






}

