package com.example.cafeluta;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class CustomBaseAdapter extends BaseAdapter {

    Context context;
    ArrayList<Bautura> bauturi;
    LayoutInflater inflater;
    OnQuantityChangeListener quantityChangeListener;
    public CustomBaseAdapter(Context ctx, ArrayList<Bautura> bauturi, OnQuantityChangeListener listener){
    this.context=ctx;
    this.bauturi=bauturi;
    inflater=LayoutInflater.from(ctx);
    this.quantityChangeListener=listener;
    }


    @Override
    public int getCount() {
        return bauturi.size();
    }

    @Override
    public Object getItem(int position) {
		return bauturi.get(position);
    }

    @Override
    public long getItemId(int position) {
		return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
		ViewHolder holder;
		if (convertView == null) {
			convertView = inflater.inflate(R.layout.item_bautura, parent, false);
			holder = new ViewHolder();
			holder.txtView = (TextView) convertView.findViewById(R.id.numeBautura);
			holder.img = (ImageView) convertView.findViewById(R.id.imagineBautura);
            holder.pretBautura = (TextView) convertView.findViewById(R.id.pretBautura);
            holder.btnAdauga = convertView.findViewById(R.id.btn_adauga);
			convertView.setTag(holder);
		} else {
			holder = (ViewHolder) convertView.getTag();
		}

		Bautura item = bauturi.get(position);
		holder.txtView.setText(item.getDenumire());
        holder.pretBautura.setText(String.format("%.2f RON", item.getPret()));
		holder.img.setImageResource(item.getImage());

        holder.btnAdauga.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                item.cresteCantitate();
                Toast.makeText(context, item.getDenumire()+ " adaugata in cos!", Toast.LENGTH_SHORT).show();

                if (quantityChangeListener!=null){
                    quantityChangeListener.onQuantityChanged();
                }
            }
        });

		return convertView;
    }

	static class ViewHolder {
		TextView txtView;
        TextView pretBautura;
		ImageView img;
        Button btnAdauga;
	}
}
