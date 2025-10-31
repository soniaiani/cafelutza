package com.example.cafeluta;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import android.widget.Button;

import java.util.ArrayList;

public class CheckoutAdapter extends BaseAdapter {

	private final Context context;
	private final ArrayList<Bautura> items;
    private final LayoutInflater inflater;
    private final OnCartChangeListener cartChangeListener;

    public CheckoutAdapter(Context context, ArrayList<Bautura> items, OnCartChangeListener listener) {
		this.context = context;
		this.items = items;
		this.inflater = LayoutInflater.from(context);
        this.cartChangeListener = listener;
	}

	@Override
	public int getCount() {
		return items.size();
	}

	@Override
	public Object getItem(int position) {
		return items.get(position);
	}

	@Override
	public long getItemId(int position) {
		return position;
	}

	@Override
	public View getView(int position, View convertView, ViewGroup parent) {
		ViewHolder holder;
		if (convertView == null) {
			convertView = inflater.inflate(R.layout.item_checkout, parent, false);
			holder = new ViewHolder();
            holder.tvName = (TextView) convertView.findViewById(R.id.tv_name);
            holder.tvQtyPrice = (TextView) convertView.findViewById(R.id.tv_qty_price);
            holder.tvSubtotal = (TextView) convertView.findViewById(R.id.tv_subtotal);
            holder.btnMinus = (Button) convertView.findViewById(R.id.btn_minus);
            holder.btnPlus = (Button) convertView.findViewById(R.id.btn_plus);
			convertView.setTag(holder);
		} else {
			holder = (ViewHolder) convertView.getTag();
		}

		Bautura b = items.get(position);
		holder.tvName.setText(b.getDenumire());
        holder.tvQtyPrice.setText(String.format("x%d  %.2f RON", b.getCantitate(), b.getPret()));
        holder.tvSubtotal.setText(String.format("%.2f RON", b.getSubtotal()));

        holder.btnPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                b.cresteCantitate();
                notifyDataSetChanged();
                if (cartChangeListener != null) cartChangeListener.onCartChanged();
            }
        });

        holder.btnMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                b.scadeCantitate();
                if (b.getCantitate() == 0) {
                    items.remove(position);
                }
                notifyDataSetChanged();
                if (cartChangeListener != null) cartChangeListener.onCartChanged();
            }
        });
		return convertView;
	}

	static class ViewHolder {
		TextView tvName;
		TextView tvQtyPrice;
		TextView tvSubtotal;
        Button btnMinus;
        Button btnPlus;
	}
}


