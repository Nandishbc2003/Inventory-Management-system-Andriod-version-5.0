package com.inventorypro.app.data.local
import android.content.Context
import androidx.room.*
import com.inventorypro.app.data.model.*
import kotlinx.coroutines.flow.Flow

@Dao interface ProductDao{
 @Query("SELECT * FROM products ORDER BY name") fun all():Flow<List<Product>>
 @Insert suspend fun insert(p:Product):Long
 @Update suspend fun update(p:Product)
 @Delete suspend fun delete(p:Product)
 @Query("SELECT * FROM products WHERE stock<=reorderPoint") fun lowStock():Flow<List<Product>>
}
@Dao interface PartyDao{
 @Query("SELECT * FROM parties ORDER BY name") fun all():Flow<List<Party>>
 @Insert suspend fun insert(p:Party)
 @Delete suspend fun delete(p:Party)
}
@Dao interface TxnDao{
 @Query("SELECT * FROM transactions ORDER BY date DESC") fun all():Flow<List<StockTransaction>>
 @Insert suspend fun insert(t:StockTransaction)
}
@Dao interface OrderDao{
 @Query("SELECT * FROM orders ORDER BY date DESC") fun all():Flow<List<OrderDoc>>
 @Insert suspend fun insert(o:OrderDoc)
 @Update suspend fun update(o:OrderDoc)
}
@Dao interface MasterDao{
 @Query("SELECT * FROM categories") fun categories():Flow<List<Category>>
 @Insert suspend fun insertCategory(c:Category)
 @Query("SELECT * FROM warehouses") fun warehouses():Flow<List<Warehouse>>
 @Insert suspend fun insertWarehouse(w:Warehouse)
}
@Database(entities=[Product::class,Category::class,Party::class,StockTransaction::class,OrderDoc::class,Warehouse::class],version=1,exportSchema=false)
abstract class AppDatabase:RoomDatabase(){
 abstract fun productDao():ProductDao; abstract fun partyDao():PartyDao
 abstract fun txnDao():TxnDao; abstract fun orderDao():OrderDao; abstract fun masterDao():MasterDao
 companion object{
  @Volatile private var INSTANCE:AppDatabase?=null
  fun get(ctx:Context)=INSTANCE?:synchronized(this){
   Room.databaseBuilder(ctx.applicationContext,AppDatabase::class.java,"inventorypro.db").fallbackToDestructiveMigration().build().also{INSTANCE=it}
  }
 }
}
