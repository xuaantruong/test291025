package com.example.maixuantruong_ktra;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

import com.example.maixuantruong_ktra.model.Contact;
import com.example.maixuantruong_ktra.utils.SharedPreferencesManager;

import java.util.List;

public class AddContactActivity extends AppCompatActivity {
    private EditText etName, etPhone, etEmail;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact); // Đảm bảo layout này tồn tại

        etName = findViewById(R.id.et_name);
        etPhone = findViewById(R.id.et_phone);
        etEmail = findViewById(R.id.et_email);
        btnSave = findViewById(R.id.btn_save);

        btnSave.setOnClickListener(v -> saveNewContact());
    }

    private void saveNewContact() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            // Hiển thị Toast hoặc lỗi nếu thiếu thông tin bắt buộc
            return;
        }

        // 1. Tạo Contact mới
        Contact newContact = new Contact(name, phone, email);

        // 2. Lấy danh sách hiện tại
        List<Contact> currentContacts = SharedPreferencesManager.getContacts(this);

        // 3. Thêm Contact mới vào danh sách
        currentContacts.add(newContact);

        // 4. Lưu lại danh sách mới vào SharedPreferences
        SharedPreferencesManager.saveContacts(this, currentContacts);

        // 5. Quay về MainActivity
        finish();
        // Sau khi finish, MainActivity.onResume() sẽ được gọi và tự động làm mới danh sách
    }
}