package com.example.shopeasy.core.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.shopeasy.core.database.dao.AppMetadataDao;
import com.example.shopeasy.core.database.entity.AppMetadataEntity;

@Database(
        entities = {
                AppMetadataEntity.class
        },
        version = 1,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    public abstract AppMetadataDao appMetadataDao();

    public static AppDatabase getInstance(
            android.content.Context context
    ) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = androidx.room.Room
                            .databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "shopeasy_database"
                            )
                            .build();
                }
            }
        }

        return INSTANCE;
    }
}