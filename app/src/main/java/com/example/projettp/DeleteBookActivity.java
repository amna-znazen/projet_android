package com.example.projettp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class DeleteBookActivity extends AppCompatActivity {

    EditText etTitre;

    Button supprimer;
    Button btnRetour;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_book);

        etTitre = findViewById(R.id.etTitre);

        supprimer = findViewById(R.id.btnDelete);
        btnRetour = findViewById(R.id.btnRetour);

        db = new DatabaseHelper(this);

        supprimer.setOnClickListener(v -> {

            String titre =
                    etTitre.getText().toString().trim();

            if (titre.isEmpty()) {

                Toast.makeText(
                        this,
                        "Veuillez saisir le titre du livre",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            new AlertDialog.Builder(this)
                    .setTitle("Confirmation")
                    .setMessage(
                            "Êtes-vous sûr de vouloir supprimer ce livre ?")

                    .setPositiveButton(
                            "Oui",
                            (dialog, which) -> {

                                int result =
                                        db.deleteBookByTitle(titre);

                                if (result > 0) {

                                    Toast.makeText(
                                            this,
                                            "Livre supprimé",
                                            Toast.LENGTH_SHORT
                                    ).show();

                                    etTitre.setText("");

                                } else {

                                    Toast.makeText(
                                            this,
                                            "Livre introuvable",
                                            Toast.LENGTH_SHORT
                                    ).show();
                                }
                            })

                    .setNegativeButton(
                            "Non",
                            null)

                    .show();
        });

        btnRetour.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            DeleteBookActivity.this,
                            MenuActivity.class
                    );

            startActivity(intent);
            finish();
        });
    }
}