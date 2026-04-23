package com.example.pollytics.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.pollytics.model.Candidato;
import com.example.pollytics.model.Pesquisa;
import com.example.pollytics.model.Problema;

@Database(entities = {Candidato.class, Pesquisa.class, Problema.class}, version = 7, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract CandidatoDAO candidatoDAO();
    public abstract PesquisaDAO pesquisaDAO();
    public abstract ProblemaDAO problemaDAO();
    
    private static volatile AppDatabase INSTANCE;
    
    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "pollytics_database_final"
                    )
                    .fallbackToDestructiveMigrationOnDowngrade()
                    .build();
                }
            }
        }
        return INSTANCE;
    }
}
