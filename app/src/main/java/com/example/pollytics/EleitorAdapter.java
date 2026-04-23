package com.example.pollytics;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.pollytics.model.Pesquisa;

import java.util.List;

public class EleitorAdapter extends BaseAdapter {

    Context context;
    List<Pesquisa> lista;

    public EleitorAdapter(Context context, List<Pesquisa> lista) {
        this.context = context;
        this.lista = lista;
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return lista.get(position).id;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_eleitores, parent, false);
        }

        Pesquisa p = lista.get(position);

        TextView nome = convertView.findViewById(R.id.txtNome);
        TextView celular = convertView.findViewById(R.id.txtCelular);
        TextView data = convertView.findViewById(R.id.txtData);
        TextView local = convertView.findViewById(R.id.txtLocalizacao);

        nome.setText("Nome: " + p.nome);
        celular.setText("Celular: " + p.celular);
        data.setText("Data: " + p.dataHora);
        local.setText("Lat: " + p.latitude + " | Long: " + p.longitude);

        return convertView;
    }
}
