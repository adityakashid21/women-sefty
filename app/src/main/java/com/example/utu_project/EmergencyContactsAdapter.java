package com.example.utu_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import java.util.List;

public class EmergencyContactsAdapter extends BaseAdapter {

    private Context context;
    private List<EmergencyContact> contactsList;
    private EmergencyContactsActivity activity;

    public EmergencyContactsAdapter(Context context, List<EmergencyContact> contactsList) {
        this.context = context;
        this.contactsList = contactsList;
        this.activity = (EmergencyContactsActivity) context;
    }

    @Override
    public int getCount() {
        return contactsList.size();
    }

    @Override
    public Object getItem(int position) {
        return contactsList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.contact_item, parent, false);
            holder = new ViewHolder();
            holder.nameTextView = convertView.findViewById(R.id.nameTextView);
            holder.phoneTextView = convertView.findViewById(R.id.phoneTextView);
            holder.callButton = convertView.findViewById(R.id.callButton);
            holder.removeButton = convertView.findViewById(R.id.removeButton);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        EmergencyContact contact = contactsList.get(position);
        holder.nameTextView.setText(contact.getName());
        holder.phoneTextView.setText(contact.getPhoneNumber());

        // Set click listeners
        final String phoneNumber = contact.getPhoneNumber();
        final int itemPosition = position;

        holder.callButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.callContact(phoneNumber);
            }
        });

        holder.removeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.removeContact(itemPosition);
            }
        });

        return convertView;
    }

    private static class ViewHolder {
        TextView nameTextView;
        TextView phoneTextView;
        ImageButton callButton;
        ImageButton removeButton;
    }
} 