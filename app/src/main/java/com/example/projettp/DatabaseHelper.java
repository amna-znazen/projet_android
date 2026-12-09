package com.example.projettp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, "Bibliotheque.db", null, 5);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable =
                "CREATE TABLE livre (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "titre TEXT, " +
                        "auteur TEXT, " +
                        "pages_total INTEGER, " +
                        "pages_lues INTEGER, " +
                        "statut TEXT, " +
                        "description TEXT, " +
                        "note INTEGER, " +
                        "favori INTEGER" +
                        ")";

        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS livre");
        onCreate(db);
    }

    // AJOUTER LIVRE

    public boolean addBook(
            String titre,
            String auteur,
            int pages_total,
            int pages_lues,
            String statut,
            String description,
            int favori) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues cv =
                new ContentValues();

        cv.put("titre", titre);
        cv.put("auteur", auteur);
        cv.put("pages_total", pages_total);
        cv.put("pages_lues", pages_lues);
        cv.put("statut", statut);
        cv.put("description", description);

        cv.put("note", 0);
        cv.put("favori", favori);

        long result =
                db.insert(
                        "livre",
                        null,
                        cv
                );

        return result != -1;
    }

    // AFFICHAGE

    public Cursor getBooks() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM livre",
                null
        );
    }

    // RECHERCHE

    public Cursor searchBook(String titre) {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM livre WHERE titre LIKE ?",
                new String[]{
                        "%" + titre + "%"
                }
        );
    }

    // SUPPRESSION

    public int deleteBookByTitle(String titre) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        return db.delete(
                "livre",
                "titre=?",
                new String[]{titre}
        );
    }

    // MODIFICATION

    public int updateBookByTitle(
            String titre,
            int pages_lues,
            String statut,
            String description,
            int note) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues cv =
                new ContentValues();

        cv.put("pages_lues", pages_lues);
        cv.put("statut", statut);
        cv.put("description", description);
        cv.put("note", note);

        return db.update(
                "livre",
                cv,
                "titre=?",
                new String[]{titre}
        );
    }

    // FAVORI

    public void updateFavori(
            String titre,
            int favori) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues cv =
                new ContentValues();

        cv.put("favori", favori);

        db.update(
                "livre",
                cv,
                "titre=?",
                new String[]{titre}
        );
    }

    // STATISTIQUES

    public int getTotalBooks() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM livre",
                        null
                );

        return cursor.getCount();
    }

    public int getBooksEnAttente() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM livre WHERE statut='En attente'",
                        null
                );

        return cursor.getCount();
    }

    public int getBooksEnCours() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM livre WHERE statut='En cours'",
                        null
                );

        return cursor.getCount();
    }

    public int getBooksTermines() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM livre WHERE statut='Terminé'",
                        null
                );

        return cursor.getCount();
    }
    public Cursor getFavoris() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM livre WHERE favori = 1",
                null
        );
    }
}