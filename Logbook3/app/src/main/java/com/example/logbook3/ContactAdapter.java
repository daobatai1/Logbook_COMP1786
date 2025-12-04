package com.example.logbook3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;


public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {

    private List<Contact> contactList;
    private Context context;           // Context để sử dụng LayoutInflater


    public ContactAdapter(Context context, List<Contact> contactList) {
        this.context = context;
        this.contactList = contactList;
    }


    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        LayoutInflater inflater = LayoutInflater.from(context);

        View contactView = inflater.inflate(R.layout.item_contact, parent, false);

        return new ContactViewHolder(contactView);
    }


    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {

        Contact contact = contactList.get(position);


        holder.tvName.setText(contact.getName());
        holder.tvEmail.setText(contact.getEmail());


        int avatarId = contact.getAvatarId();
        if (avatarId != 0) {
            holder.ivAvatar.setImageResource(avatarId);
        } else {
            holder.ivAvatar.setImageResource(R.mipmap.ic_launcher);
        }
    }


    @Override
    public int getItemCount() {
        return contactList.size();
    }



    public class ContactViewHolder extends RecyclerView.ViewHolder {
        public ImageView ivAvatar;
        public TextView tvName;
        public TextView tvEmail;


        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);

            ivAvatar = itemView.findViewById(R.id.item_avatar);
            tvName = itemView.findViewById(R.id.item_name);
            tvEmail = itemView.findViewById(R.id.item_email);
        }
    }
}
