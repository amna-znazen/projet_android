package com.example.projettp;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ViewBooksActivity extends AppCompatActivity {

    TextView tvBooks;
    Button btnRetour;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_books);

        tvBooks = findViewById(R.id.tvBooks);
        btnRetour = findViewById(R.id.btnRetour);

        db = new DatabaseHelper(this);

        Cursor cursor = db.getBooks();

        StringBuilder builder =
                new StringBuilder();

        while (cursor.moveToNext()) {

            int pagesTotal =
                    cursor.getInt(3);

            int pagesLues =
                    cursor.getInt(4);

            String statut =
                    cursor.getString(5);

            String description =
                    cursor.getString(6);

            int note =
                    cursor.getInt(7);

            int favori =
                    cursor.getInt(8);

            double pourcentage = 0;

            if (pagesTotal > 0) {

                pourcentage =
                        (pagesLues * 100.0)
                                / pagesTotal;
            }

            if (favori == 1) {

                builder.append("❤️ ");
            }

            builder.append("📖 ")
                    .append(cursor.getString(1))

                    .append("\n✍ Auteur : ")
                    .append(cursor.getString(2));

            builder.append("\n⭐ Note : ");

            for (int i = 0; i < note; i++) {
                builder.append("⭐");
            }

            builder.append("\n📄 Progression : ")
                    .append(pagesLues)
                    .append("/")
                    .append(pagesTotal)

                    .append(" (")
                    .append(
                            String.format(
                                    "%.1f",
                                    pourcentage
                            )
                    )
                    .append("%)");

            builder.append("\n📊 Barre : ");

            int progress =
                    (int) pourcentage;

            int blocs =
                    progress / 10;

            for(int i=0;i<blocs;i++){

                builder.append("█");
            }

            for(int i=blocs;i<10;i++){

                builder.append("░");
            }

            builder.append("\n📌 Statut : ")
                    .append(statut)

                    .append("\n📝 Description : ")
                    .append(description)

                    .append("\n\n━━━━━━━━━━━━━━━━━━━━━━\n\n");
        }

        tvBooks.setText(
                builder.toString()
        );

        btnRetour.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            ViewBooksActivity.this,
                            MenuActivity.class
                    );

            startActivity(intent);
            finish();
        });
    }
}