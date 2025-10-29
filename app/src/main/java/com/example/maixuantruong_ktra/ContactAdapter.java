package com.example.maixuantruong_ktra;
// Tạo package 'adapter'

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.maixuantruong_ktra.model.Contact;

import java.util.ArrayList;
import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> implements Filterable {

    private List<Contact> contactList;
    private List<Contact> contactListFiltered; // Danh sách dùng để lọc

    public ContactAdapter(List<Contact> contactList) {
        this.contactList = contactList;
        this.contactListFiltered = contactList; // Ban đầu, danh sách lọc bằng danh sách gốc
    }

    // Phương thức này dùng để cập nhật dữ liệu từ MainActivity
    public void setContactList(List<Contact> newContacts) {
        this.contactList = newContacts;
        this.contactListFiltered = newContacts;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_contact, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = contactListFiltered.get(position);
        holder.tvName.setText(contact.getName());
        holder.tvDetail.setText(contact.getPhone() + " | " + contact.getEmail());
    }

    @Override
    public int getItemCount() {
        return contactListFiltered.size();
    }

    // Class ViewHolder
    public static class ContactViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDetail;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_contact_name);
            tvDetail = itemView.findViewById(R.id.tv_contact_detail);
        }
    }

    // ------------------- LOGIC TÌM KIẾM (FILTERABLE) -------------------
    @Override
    public Filter getFilter() {
        return new Filter() {
            // Chạy trong background thread
            @Override
            protected FilterResults performFiltering(CharSequence charSequence) {
                String charString = charSequence.toString().toLowerCase();

                if (charString.isEmpty()) {
                    contactListFiltered = contactList; // Nếu rỗng, hiển thị danh sách gốc
                } else {
                    List<Contact> filteredList = new ArrayList<>();
                    for (Contact row : contactList) {
                        // Lọc theo Tên hoặc Số điện thoại (tùy yêu cầu)
                        if (row.getName().toLowerCase().contains(charString) ||
                                row.getPhone().contains(charSequence)) {
                            filteredList.add(row);
                        }
                    }
                    contactListFiltered = filteredList;
                }

                FilterResults filterResults = new FilterResults();
                filterResults.values = contactListFiltered;
                return filterResults;
            }

            // Chạy trên Main thread
            @Override
            protected void publishResults(CharSequence charSequence, FilterResults filterResults) {
                // Cập nhật danh sách hiển thị
                contactListFiltered = (ArrayList<Contact>) filterResults.values;
                notifyDataSetChanged();
            }
        };
    }
}
