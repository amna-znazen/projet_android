package com.example.projettp;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class FavorisActivity extends AppCompatActivity {

    TextView tvFavoris;
    Button btnRetour;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favoris);

        tvFavoris =
                findViewById(R.id.tvFavoris);

        btnRetour =
                findViewById(R.id.btnRetour);

        db = new DatabaseHelper(this);

        Cursor cursor =
                db.getFavoris();

        StringBuilder builder =
                new StringBuilder();

        while(cursor.moveToNext()){

            builder.append("❤️ ")
                    .append(cursor.getString(1))

                    .append("\n✍ Auteur : ")
                    .append(cursor.getString(2))

                    .append("\n⭐ Note : ")
                    .append(cursor.getInt(7))

                    .append("\n\n━━━━━━━━━━━━━━\n\n");
        }

        if(cursor.getCount()==0){

            builder.append(
                    "Aucun livre favori"
            );
        }

        tvFavoris.setText(
                builder.toString()
        );

        btnRetour.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            FavorisActivity.this,
                            MenuActivity.class
                    );

            startActivity(intent);

            finish();
        });
    }
}