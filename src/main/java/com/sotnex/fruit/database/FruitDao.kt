[Earlier content for /workspace/src/main/java/com/sotnex/fruit/database/FruitDao.kt (942 chars, already written to disk). The module surface below may not show every signature you need — re-read with read_file before editing this file again, OR before importing/calling anything from it in another file. Do not recreate it from scratch and do not guess a function's parameters from memory.
Module surface:
import com.sotnex.fruit.model.Fruit
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
@Dao
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    @Query("SELECT * FROM fruits ORDER BY name ASC")
    @Query("SELECT * FROM fruits WHERE name LIKE :search")
    @Query("DELETE FROM fruits")]