package com.example.maixuantruong_ktra;


import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.maixuantruong_ktra.AddContactActivity;
import com.example.maixuantruong_ktra.ContactAdapter;
import com.example.maixuantruong_ktra.R;
import com.example.maixuantruong_ktra.model.Contact;
import com.example.maixuantruong_ktra.utils.SharedPreferencesManager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private ContactAdapter adapter;
    private FloatingActionButton fabAdd;
    private EditText etSearch;
    private List<Contact> contactList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Đảm bảo layout này tồn tại

        recyclerView = findViewById(R.id.recycler_view_contacts);
        fabAdd = findViewById(R.id.fab_add_contact);
        etSearch = findViewById(R.id.et_search);

        setupRecyclerView();
        setupListeners();
    }

    // 1. Setup RecyclerView
    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        // Lấy dữ liệu và gán Adapter lần đầu
        contactList = SharedPreferencesManager.getContacts(this);
        adapter = new ContactAdapter(contactList);
        recyclerView.setAdapter(adapter);
    }

    // 2. Setup Listener (FAB và Tìm kiếm)
    private void setupListeners() {
        // Mở màn hình thêm danh bạ
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddContactActivity.class);
            startActivity(intent);
        });

        // Xử lý Tìm kiếm realtime
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Gọi phương thức lọc của Adapter
                adapter.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    // 3. Làm mới danh sách khi quay lại màn hình
    @Override
    protected void onResume() {
        super.onResume();
        // Lấy lại dữ liệu mới nhất từ SharedPreferences
        List<Contact> updatedContacts = SharedPreferencesManager.getContacts(this);

        // Cập nhật Adapter
        adapter.setContactList(updatedContacts);

        // Xóa nội dung tìm kiếm cũ (nếu muốn)
        etSearch.setText("");
    }
}