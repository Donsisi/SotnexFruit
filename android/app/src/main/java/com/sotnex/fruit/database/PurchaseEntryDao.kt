[Earlier content for /workspace/src/main/java/com/sotnex/fruit/database/PurchaseEntryDao.kt (973 chars, already written to disk). The module surface below may not show every signature you need — re-read with read_file before editing this file again, OR before importing/calling anything from it in another file. Do not recreate it from scratch and do not guess a function's parameters from memory.
Module surface:
import com.sotnex.fruit.model.PurchaseEntry
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
@Dao
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    @Query("SELECT * FROM purchase_entries WHERE fruitId = :fruitId ORDER BY dateJalali DESC")
    @Query("SELECT * FROM purchase_entries ORDER BY dateJalali DESC LIMIT 30")
    @Query("SELECT * FROM purchase_entries WHERE dateJalali >= :start AND dateJalali <= :end ORDER BY dateJalali DESC")
    @Query("SELECT * FROM purchase_entries WHERE fruitId = :fruitId")
    @Query("DELETE FROM purchase_entries")]