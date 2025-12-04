package com.example.currencyratesapp;   // <-- make sure this matches the package of your app

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements DataLoader.OnDataLoadedListener {

    // URL for currency rates
    private static final String RATES_URL = "https://open.er-api.com/v6/latest/USD";

    private EditText editTextFilter;
    private ListView listViewRates;

    private ArrayAdapter<String> adapter;
    private final List<String> displayList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);   // uses your activity_main.xml

        // connect Java to the views in activity_main.xml
        editTextFilter = findViewById(R.id.editTextFilter);
        listViewRates = findViewById(R.id.listViewRates);

        // create adapter for the ListView
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                displayList
        );
        listViewRates.setAdapter(adapter);

        setupFilter();
        loadData();   // start downloading in background
    }

    // filter the list as the user types
    private void setupFilter() {
        editTextFilter.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    // start AsyncTask
    private void loadData() {
        DataLoader loader = new DataLoader(this);
        loader.execute(RATES_URL);
    }

    // called when DataLoader succeeds
    @Override
    public void onDataLoaded(List<CurrencyRate> rates) {
        displayList.clear();
        for (CurrencyRate rate : rates) {
            displayList.add(rate.getCurrencyCode() + " - " + rate.getRate());
        }
        adapter.notifyDataSetChanged();
    }

    // called when DataLoader fails
    @Override
    public void onError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}
