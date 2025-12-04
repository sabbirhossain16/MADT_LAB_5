package com.example.currencyratesapp;   // <-- same package as MainActivity

import android.os.AsyncTask;

import org.json.JSONException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

// AsyncTask<Params, Progress, Result>
public class DataLoader extends AsyncTask<String, Void, List<CurrencyRate>> {

    // This lets DataLoader talk back to MainActivity
    public interface OnDataLoadedListener {
        void onDataLoaded(List<CurrencyRate> rates);
        void onError(String message);
    }

    private final OnDataLoadedListener listener;

    public DataLoader(OnDataLoadedListener listener) {
        this.listener = listener;
    }

    @Override
    protected List<CurrencyRate> doInBackground(String... params) {
        String urlString = params[0];

        try {
            String json = downloadUrl(urlString);        // download JSON text
            return Parser.parseJson(json);               // convert to objects

        } catch (IOException e) {
            e.printStackTrace();
            cancel(true); // will trigger onCancelled()
            return null;

        } catch (JSONException e) {
            e.printStackTrace();
            cancel(true);
            return null;
        }
    }

    @Override
    protected void onPostExecute(List<CurrencyRate> currencyRates) {
        // back on main thread
        if (listener != null && currencyRates != null) {
            listener.onDataLoaded(currencyRates);
        }
    }

    @Override
    protected void onCancelled() {
        if (listener != null) {
            listener.onError("Error: could not load data.");
        }
    }

    // actually does the HTTP download
    private String downloadUrl(String urlString) throws IOException {
        HttpURLConnection connection = null;
        BufferedReader reader = null;

        try {
            URL url = new URL(urlString);
            connection = (HttpURLConnection) url.openConnection();

            connection.setConnectTimeout(10000);
            connection.setReadTimeout(15000);
            connection.setRequestMethod("GET");
            connection.connect();

            InputStream inputStream = connection.getInputStream();
            reader = new BufferedReader(new InputStreamReader(inputStream));

            StringBuilder builder = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }

            return builder.toString();

        } catch (MalformedURLException e) {
            throw new IOException("Invalid URL", e);
        } finally {
            if (reader != null) {
                reader.close();
            }
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}
