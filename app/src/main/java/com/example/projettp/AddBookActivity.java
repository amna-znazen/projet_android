package com.example.projettp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class AddBookActivity extends AppCompatActivity {

    EditText titre, auteur, pagesTotal;

    Button ajouter;
    Button btnRetour;

    CheckBox checkFavori;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_book);

        titre = findViewById(R.id.titre);
        auteur = findViewById(R.id.auteur);
        pagesTotal = findViewById(R.id.pages_total);

        checkFavori =
                findViewById(R.id.checkFavori);

        ajouter = findViewById(R.id.ajouter);
        btnRetour = findViewById(R.id.btnRetour);

        db = new DatabaseHelper(this);

        ajouter.setOnClickListener(v -> {

            String titreLivre =
                    titre.getText().toString().trim();

            String auteurLivre =
                    auteur.getText().toString().trim();

            String pages =
                    pagesTotal.getText().toString().trim();

            if(titreLivre.isEmpty()
                    || auteurLivre.isEmpty()
                    || pages.isEmpty()) {

                Toast.makeText(
                        this,
                        "Remplir tous les champs",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            int nbPages =
                    Integer.parseInt(pages);

            int favori = 0;

            if(checkFavori.isChecked()){
                favori = 1;
            }

            boolean result =
                    db.addBook(
                            titreLivre,
                            auteurLivre,
                            nbPages,
                            0,
                            "En attente",
                            "",
                            favori
                    );

            if(result){

                new AlertDialog.Builder(this)
                        .setTitle("✅ Succès")
                        .setMessage("Livre ajouté avec succès")

                        .setPositiveButton(
                                "Ajouter un autre",
                                (dialog, which) -> {

                                    titre.setText("");
                                    auteur.setText("");
                                    pagesTotal.setText("");

                                    checkFavori.setChecked(false);

                                    titre.requestFocus();
                                })

                        .setNegativeButton(
                                "Retour au menu",
                                (dialog, which) -> {

                                    Intent intent =
                                            new Intent(
                                                    AddBookActivity.this,
                                                    MenuActivity.class
                                            );

                                    startActivity(intent);
                                    finish();
                                })

                        .show();

            } else {

                Toast.makeText(
                        this,
                        "Erreur lors de l'ajout",
                        Toast.LENGTH_SHORT
                ).show();
            }

        });

        btnRetour.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            AddBookActivity.this,
                            MenuActivity.class
                    );

            startActivity(intent);
            finish();
        });
    }
}