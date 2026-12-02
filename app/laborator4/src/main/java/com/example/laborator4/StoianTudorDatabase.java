package com.example.laborator4;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {StoianTudor.class}, version = 1)
public abstract class StoianTudorDatabase extends RoomDatabase {
    public abstract StoianTudorDAO stoianTudorDAO();
}
