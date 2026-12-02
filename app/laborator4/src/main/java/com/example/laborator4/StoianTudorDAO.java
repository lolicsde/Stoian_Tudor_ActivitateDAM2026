package com.example.laborator4;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface StoianTudorDAO {
    @Insert
    void insertTastatura(StoianTudor tastatura);

    @Query("SELECT * FROM Tastatura")
    List<StoianTudor> getAllStoianTudor();

    @Query("SELECT * FROM Tastatura WHERE mecanica = 1")
    List<StoianTudor> getStoianTudorByMecanica();

    @Update
    void update(StoianTudor tastatura);

    @Delete
    void delete(StoianTudor tastatura);

}
