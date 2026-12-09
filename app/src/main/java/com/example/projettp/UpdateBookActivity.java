package com.example.projettp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UpdateBookActivity extends AppCompatActivity {

    EditText etTitre;
    EditText etPagesLues;
    EditText etDescription;

    Spinner spinnerStatut;
    Spinner spinnerNote;

    CheckBox checkFavori;

    Button btnUpdate;
    Button btnRetour;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_book);

        etTitre = findViewById(R.id.etTitre);
        etPagesLues = findViewById(R.id.etPagesLues);
        etDescription = findViewById(R.id.etDescription);

        spinnerStatut = findViewById(R.id.spinnerStatut);
        spinnerNote = findViewById(R.id.spinnerNote);

        checkFavori = findViewById(R.id.checkFavori);

        btnUpdate = findViewById(R.id.btnUpdate);
        btnRetour = findViewById(R.id.btnRetour);

        db = new DatabaseHelper(this);

        String[] statuts = {
                "En attente",
                "En cours",
                "Terminé"
        };

        ArrayAdapter<String> statutAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        statuts
                );

        statutAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerStatut.setAdapter(statutAdapter);

        String[] notes = {
                "⭐ 1",
                "⭐⭐ 2",
                "⭐⭐⭐ 3",
                "⭐⭐⭐⭐ 4",
                "⭐⭐⭐⭐⭐ 5"
        };

        ArrayAdapter<String> noteAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        notes
                );

        noteAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerNote.setAdapter(noteAdapter);

        btnUpdate.setOnClickListener(v -> {

            String titre =
                    etTitre.getText().toString().trim();

            String pages =
                    etPagesLues.getText().toString().trim();

            String description =
                    etDescription.getText().toString().trim();

            if (titre.isEmpty() || pages.isEmpty()) {

                Toast.makeText(
                        this,
                        "Remplir les champs obligatoires",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            int pagesLues =
                    Integer.parseInt(pages);

            String statut =
                    spinnerStatut.getSelectedItem().toString();

            int note =
                    spinnerNote.getSelectedItemPosition() + 1;

            int favori = 0;

            if (checkFavori.isChecked()) {
                favori = 1;
            }

            int result =
                    db.updateBookByTitle(
                            titre,
                            pagesLues,
                            statut,
                            description,
                            note
                    );

            if (result > 0) {

                db.updateFavori(
                        titre,
                        favori
                );

                Toast.makeText(
                        this,
                        "Livre modifié avec succès",
                        Toast.LENGTH_SHORT
                ).show();

                etTitre.setText("");
                etPagesLues.setText("");
                etDescription.setText("");

                spinnerStatut.setSelection(0);
                spinnerNote.setSelection(0);

                checkFavori.setChecked(false);

            } else {

                Toast.makeText(
                        this,
                        "Livre introuvable",
                        Toast.LENGTH_SHORT
                ).show();
            }

        });

        btnRetour.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            UpdateBookActivity.this,
                            MenuActivity.class
                    );

            startActivity(intent);
            finish();
        });
    }
}