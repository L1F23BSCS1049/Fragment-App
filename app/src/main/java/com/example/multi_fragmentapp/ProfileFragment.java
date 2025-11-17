package com.example.multi_fragmentapp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import kotlin.Suppress;

public class ProfileFragment extends Fragment {
    TextView textView;
    Button show;
    public ProfileFragment() {
        // Required empty public constructor
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Toast.makeText(getActivity(), "Profile Fragment!", Toast.LENGTH_SHORT).show();

        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        textView = view.findViewById(R.id.data);
        show = view.findViewById(R.id.showinfo);

        show.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadData();
            }
        });
        return view;
    }
    private void loadData() {

        SharedPreferences sp = getActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);

        String userName = sp.getString("username", "Not Set");
        String userEmail = sp.getString("email", "Not Set");
        String userPass = sp.getString("password", "Not Set");
        boolean notifyOn = sp.getBoolean("notifications", false);

        StringBuilder details = new StringBuilder();
        details.append("UserName: " + userName + "\n");
        details.append("Email: " + userEmail + "\n");
        details.append("Password: " + userPass + "\n");
        details.append("Notifications: " + notifyOn + "\n");

        textView.setText(details.toString());

        Toast.makeText(getActivity(), "Preferences loaded successfully.", Toast.LENGTH_SHORT).show();
    }

}