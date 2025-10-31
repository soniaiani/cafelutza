package com.example.cafeluta;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class CheckoutActivity extends AppCompatActivity implements OnCartChangeListener {

	private ArrayList<Bautura> items;
	private ListView listView;
    private TextView tvTotal;
    private Button btnPlaceOrder;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_checkout);

		listView = (ListView) findViewById(R.id.lv_checkout);
        tvTotal = (TextView) findViewById(R.id.tv_checkout_total);
        btnPlaceOrder = (Button) findViewById(R.id.btn_place_order);

		items = (ArrayList<Bautura>) getIntent().getSerializableExtra("checkout_items");
		if (items == null) {
			items = new ArrayList<>();
		}

        CheckoutAdapter adapter = new CheckoutAdapter(this, items, this);
		listView.setAdapter(adapter);

		updateTotal();

        btnPlaceOrder.setOnClickListener(v -> {
            String orderNumber = generateOrderNumber();
            new AlertDialog.Builder(CheckoutActivity.this)
                .setTitle("Confirmare comandă")
                .setMessage("Comanda #" + orderNumber + " a fost plasată!\nVă mulțumim.")
                .setPositiveButton("OK", (dialog, which) -> {
                    dialog.dismiss();
                    finish();
                })
                .setCancelable(false)
                .show();
        });
	}

	private void updateTotal(){
		double total = 0;
		for (Bautura b : items){
			total += b.getSubtotal();
		}
		tvTotal.setText(String.format("Total: %.2f RON", total));
	}

    private String generateOrderNumber(){
        long now = System.currentTimeMillis();
        // simple short hash-like number from timestamp
        return String.valueOf((now % 900000) + 100000); // 6 digits
    }

    @Override
    public void onCartChanged() {
        updateTotal();
    }
}


