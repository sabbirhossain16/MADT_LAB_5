package com.example.currencyratesapp;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Parser {

    public static List<CurrencyRate> parseJson(String jsonString) throws JSONException {
        List<CurrencyRate> result = new ArrayList<>();

        JSONObject root = new JSONObject(jsonString);
        JSONObject ratesObject = root.getJSONObject("rates");

        Iterator<String> keys = ratesObject.keys();

        while (keys.hasNext()) {
            String currencyCode = keys.next();
            double rate = ratesObject.getDouble(currencyCode);

            CurrencyRate currencyRate = new CurrencyRate(currencyCode, rate);
            result.add(currencyRate);
        }

        return result;
    }
}
