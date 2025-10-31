package com.example.cafeluta;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MeniuBauturi extends AppCompatActivity implements OnQuantityChangeListener {

    ArrayList<Bautura> bauturi=new ArrayList<>(Arrays.asList(
            new Bautura("Capuccino",13,R.drawable.capuccino),
            new Bautura("Latte",19,R.drawable.latte)));
    ListView listView;
    TextView tvTotal;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_meniu_bauturi);
        listView=(ListView) findViewById(R.id.lv_meniu_bauturi);
        tvTotal = (TextView) findViewById(R.id.tv_total);
        CustomBaseAdapter customBaseAdapter= new CustomBaseAdapter(this,bauturi,this);
        listView.setAdapter(customBaseAdapter);

        updateTotal();

        findViewById(R.id.btn_view_order).setOnClickListener(v -> {
            ArrayList<Bautura> selected = new ArrayList<>();
            for (Bautura b : bauturi){
                if (b.getCantitate() > 0){
                    selected.add(b);
                }
            }
            Intent intent = new Intent(MeniuBauturi.this, CheckoutActivity.class);
            intent.putExtra("checkout_items", selected);
            startActivity(intent);
        });





    }

    @Override
    public void onQuantityChanged(){
        updateTotal();
    }

    private void updateTotal(){
        double total = 0;
        for (Bautura b : bauturi){
            total += b.getSubtotal();
        }
        if (tvTotal != null){
            tvTotal.setText(String.format("Total: %.2f RON", total));
        }
    }
}

