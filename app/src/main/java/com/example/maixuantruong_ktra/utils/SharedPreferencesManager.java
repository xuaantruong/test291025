package com.example.maixuantruong_ktra.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.example.maixuantruong_ktra.model.Contact;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class SharedPreferencesManager
{
    private static final String PREFS_NAME = "ContactPrefs";
    private static final String KEY_CONTACTS = "contacts_list";

    public static void saveContacts(Context context, List<Contact> contacts) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        // 1. Chuyển List<Contact> thành JSON String
        Gson gson = new Gson();
        String json = gson.toJson(contacts);

        editor.putString(KEY_CONTACTS, json);
        editor.apply(); // Lưu bất đồng bộ
    }

    public static List<Contact> getContacts(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // Lấy JSON String. Nếu chưa có, trả về String rỗng "[]"
        String json = prefs.getString(KEY_CONTACTS, "[]");

        // 2. Chuyển JSON String trở lại List<Contact>
        Gson gson = new Gson();
        Type type = new TypeToken<List<Contact>>() {}.getType();

        // Trường hợp lỗi hoặc dữ liệu rỗng, trả về ArrayList rỗng
        return gson.fromJson(json, type) != null ? gson.fromJson(json, type) : new ArrayList<>();
    }
}
