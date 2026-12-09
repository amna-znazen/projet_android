package com.example.projettp;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SearchBookActivity extends AppCompatActivity {

    EditText titre;
    Button rechercher;
    TextView resultat;
    Button btnRetour;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_book);

        titre = findViewById(R.id.etTitre);
        rechercher = findViewById(R.id.btnSearch);
        resultat = findViewById(R.id.tvResult);
        btnRetour = findViewById(R.id.btnRetour);

        db = new DatabaseHelper(this);

        rechercher.setOnClickListener(v -> {

            String titreRecherche =
                    titre.getText().toString().trim();

            if (titreRecherche.isEmpty()) {

                Toast.makeText(
                        this,
                        "Veuillez saisir un titre",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            Cursor cursor =
                    db.searchBook(titreRecherche);

            if (cursor.getCount() == 0) {

                resultat.setText(
                        "Aucun livre trouvé"
                );

                return;
            }

            StringBuilder builder =
                    new StringBuilder();

            while (cursor.moveToNext()) {

                builder.append("📖 Livre : ")
                        .append(cursor.getString(1))

                        .append("\n✍ Auteur : ")
                        .append(cursor.getString(2))

                        .append("\n📄 Pages : ")
                        .append(cursor.getInt(4))
                        .append("/")
                        .append(cursor.getInt(3))

                        .append("\n📌 Statut : ")
                        .append(cursor.getString(5))

                        .append("\n📝 Description : ")
                        .append(cursor.getString(6))

                        .append("\n\n--------------------\n\n");
            }

            resultat.setText(
                    builder.toString()
            );
        });

        btnRetour.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            SearchBookActivity.this,
                            MenuActivity.class
                    );

            startActivity(intent);
            finish();
        });
    }
}