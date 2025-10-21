package com.example.medical1;

import android.os.Bundle;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ProfileActivity extends Activity {

    private Button navHome , navProfile;
    private TextView moodValue, stressValue, sleepValue;
    private TextView userName, userStatus, reminderText;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Votre layout XML

        // Initialiser les vues
        initializeViews();

        // Configurer les clics
        setupClickListeners();

        // Charger les données utilisateur
        loadUserData();
    }

    private void initializeViews() {
        // Navigation
        navHome = findViewById(R.id.navHome);

        navProfile = findViewById(R.id.navProfile);

        // Indicateurs
        moodValue = findViewById(R.id.moodValue);
        stressValue = findViewById(R.id.stressValue);
        sleepValue = findViewById(R.id.sleepValue);

        // Infos utilisateur
        userName = findViewById(R.id.userName);
        userStatus = findViewById(R.id.userStatus);
        reminderText = findViewById(R.id.reminderText);
    }

    private void setupClickListeners() {


        // Navigation - Accueil
        navHome.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                // Rafraîchir les données
                refreshData();
            }
        });


        // Navigation - Profil (déjà sur le profil)
        navProfile.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                // Déjà sur le profil, on rafraîchit
                refreshData();
            }
        });
    }

    private void loadUserData() {
        // Récupérer l'email de l'utilisateur connecté (si passé en extra)
        String userEmail = getIntent().getStringExtra("user_email");

        if (userEmail != null) {
            // Afficher le nom basé sur l'email ou d'autres données
            userName.setText(getUserNameFromEmail(userEmail));
            userStatus.setText("Connecté");
        } else {
            // Données par défaut
            userName.setText("Alex Martin");
            userStatus.setText("Bienvenue !");
        }

        // Indicateurs
        moodValue.setText("7");
        stressValue.setText("3");
        sleepValue.setText("6");

        // Rappel
        reminderText.setText("Pensez à respirer");
    }

    private String getUserNameFromEmail(String email) {
        // Logique simple pour extraire le nom de l'email
        // Exemple: "alex.martin@email.com" -> "Alex Martin"
        if (email.contains("@")) {
            String username = email.split("@")[0];
            // Capitaliser la première lettre
            if (!username.isEmpty()) {
                username = username.substring(0, 1).toUpperCase() + username.substring(1);
            }
            return username.replace('.', ' '); // Remplacer les points par des espaces
        }
        return "Utilisateur";
    }

    private void refreshData() {
        loadUserData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshData();
    }
}