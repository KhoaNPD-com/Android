package com.example.shopeasy.core.database.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.shopeasy.core.database.entity.AppMetadataEntity;

import java.util.List;

@Dao
public interface AppMetadataDao {

    @Query("SELECT * FROM app_metadata")
    List<AppMetadataEntity> getAll();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(AppMetadataEntity entity);

    @Query("DELETE FROM app_metadata")
    void clear();
}