package com.example.multi_fragmentapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.text.TextUtils;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;


public class SettingFragment extends Fragment {

    EditText name, email, password;
    Button save, reset;

    Switch notification;

    SharedPreferences sharedPreferences;


    public SettingFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Toast.makeText(getActivity(), "Setting Fragment", Toast.LENGTH_SHORT).show();
        View view = inflater.inflate(R.layout.setting_fragment, container, false);
        name = view.findViewById(R.id.name);
        email = view.findViewById(R.id.email);
        password = view.findViewById(R.id.password);
        notification = view.findViewById(R.id.notify);
        save = view.findViewById(R.id.save);
        reset = view.findViewById(R.id.reset);

        sharedPreferences = getActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        loadPreference();

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                savePreference();
            }
        });
        reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetPreference();
            }
        });

        return view;
    }

    private void savePreference() {

        String userName = name.getText().toString().trim();
        String userEmail = email.getText().toString().trim();
        String userPass = password.getText().toString().trim();
        boolean notifyOn = notification.isChecked();

        if (TextUtils.isEmpty(userName) || TextUtils.isEmpty(userEmail) || TextUtils.isEmpty(userPass)) {
            Toast.makeText(getActivity(), "Please fill in all the fields.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(userEmail).matches()) {
            Toast.makeText(getActivity(), "Invalid email format.", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("username", userName);
        editor.putString("email", userEmail);
        editor.putString("password", userPass);
        editor.putBoolean("notifications", notifyOn);
        editor.apply();

        Toast.makeText(getActivity(), "Your settings have been saved.", Toast.LENGTH_SHORT).show();
    }

    private void resetPreference() {

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        name.setText("");
        email.setText("");
        password.setText("");
        notification.setChecked(false);

        Toast.makeText(getActivity(), "Settings have been cleared.", Toast.LENGTH_SHORT).show();
    }

    private void loadPreference() {

        name.setText(sharedPreferences.getString("username", ""));
        email.setText(sharedPreferences.getString("email", ""));
        password.setText(sharedPreferences.getString("password", ""));
        notification.setChecked(sharedPreferences.getBoolean("notifications", false));
    }
}