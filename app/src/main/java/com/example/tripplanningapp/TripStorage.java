package com.example.tripplanningapp;


import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class TripStorage {

    private static final String PREF_NAME = "trip_prefs";
    private static final String KEY_TRIPS = "trips";

    public static void saveTrips(Context context, ArrayList<TripItem> list) {
        JSONArray array = new JSONArray();

        try {
            for (TripItem item : list) {
                JSONObject obj = new JSONObject();
                obj.put("id", item.getId());
                obj.put("title", item.getTitle());
                obj.put("destination", item.getDestination());
                obj.put("date", item.getDate());
                obj.put("tripType", item.getTripType());
                obj.put("requiresVisa", item.isRequiresVisa());
                obj.put("important", item.isImportant());
                obj.put("notes", item.getNotes());
                array.put(obj);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        sp.edit().putString(KEY_TRIPS, array.toString()).apply();
    }

    public static ArrayList<TripItem> loadTrips(Context context) {
        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String json = sp.getString(KEY_TRIPS, null);

        ArrayList<TripItem> list = new ArrayList<>();

        if (json == null || json.isEmpty()) return list;

        try {
            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                TripItem item = new TripItem();
                item.setId(obj.getLong("id"));
                item.setTitle(obj.getString("title"));
                item.setDestination(obj.getString("destination"));
                item.setDate(obj.getString("date"));
                item.setTripType(obj.getString("tripType"));
                item.setRequiresVisa(obj.getBoolean("requiresVisa"));
                item.setImportant(obj.getBoolean("important"));
                item.setNotes(obj.getString("notes"));
                list.add(item);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        return list;
    }
}
