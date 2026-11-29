package com.example.shopeasy.core.database.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "app_metadata")
public class AppMetadataEntity {

    @PrimaryKey
    @NonNull
    public String key;

    public String value;

    public long updatedAt;

    public AppMetadataEntity(
            @NonNull String key,
            String value,
            long updatedAt
    ) {
        this.key = key;
        this.value = value;
        this.updatedAt = updatedAt;
    }
}