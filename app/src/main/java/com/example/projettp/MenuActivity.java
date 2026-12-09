package com.example.projettp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    Button btnAjouter;
    Button btnAfficher;
    Button btnRecherche;
    Button btnSupprimer;
    Button btnModifier;
    Button btnFavoris;
    TextView tvStats;
    TextView tvTrophee;
    Switch switchTheme;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        switchTheme = findViewById(R.id.switchTheme);
        btnAjouter = findViewById(R.id.btnAjouter);
        btnAfficher = findViewById(R.id.btnAfficher);
        btnRecherche = findViewById(R.id.btnRecherche);
        btnSupprimer = findViewById(R.id.btnSupprimer);
        btnModifier = findViewById(R.id.btnModifier);
        tvStats = findViewById(R.id.tvStats);
        tvTrophee = findViewById(R.id.tvTrophee);
        btnFavoris = findViewById(R.id.btnFavoris);
        db = new DatabaseHelper(this);

        tvStats.setText(
                "📚 Total : " + db.getTotalBooks()
                        + "\n⏳ En attente : " + db.getBooksEnAttente()
                        + "\n📖 En cours : " + db.getBooksEnCours()
                        + "\n✅ Terminés : " + db.getBooksTermines()
        );

        int livresTermines =
                db.getBooksTermines();

        if (livresTermines >= 20) {

            tvTrophee.setText(
                    "🥇 Lecteur Expert"
            );

        } else if (livresTermines >= 10) {

            tvTrophee.setText(
                    "🥈 Lecteur Confirmé"
            );

        } else if (livresTermines >= 5) {

            tvTrophee.setText(
                    "🥉 Lecteur Débutant"
            );

        } else {

            tvTrophee.setText(
                    "📚 Continuez à lire"
            );
        }

        btnAjouter.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                MenuActivity.this,
                                AddBookActivity.class)));

        btnAfficher.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                MenuActivity.this,
                                ViewBooksActivity.class)));

        btnRecherche.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                MenuActivity.this,
                                SearchBookActivity.class)));

        btnSupprimer.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                MenuActivity.this,
                                DeleteBookActivity.class)));

        btnModifier.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                MenuActivity.this,
                                UpdateBookActivity.class)));
        btnFavoris.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                MenuActivity.this,
                                FavorisActivity.class)));
        switchTheme.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    if (isChecked) {

                        AppCompatDelegate.setDefaultNightMode(
                                AppCompatDelegate.MODE_NIGHT_YES
                        );

                    } else {

                        AppCompatDelegate.setDefaultNightMode(
                                AppCompatDelegate.MODE_NIGHT_NO
                        );
                    }
                });
    }
}