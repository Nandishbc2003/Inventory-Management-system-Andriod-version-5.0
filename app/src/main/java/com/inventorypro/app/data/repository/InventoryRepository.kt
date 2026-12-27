package com.inventorypro.app.data.repository
import com.inventorypro.app.data.local.AppDatabase
import com.inventorypro.app.data.model.*
class InventoryRepository(private val db:AppDatabase){
 val products=db.productDao().all(); val parties=db.partyDao().all()
 val transactions=db.txnDao().all(); val orders=db.orderDao().all()
 val categories=db.masterDao().categories(); val warehouses=db.masterDao().warehouses()
 suspend fun addProduct(p:Product)=db.productDao().insert(p)
 suspend fun updateProduct(p:Product)=db.productDao().update(p)
 suspend fun deleteProduct(p:Product)=db.productDao().delete(p)
 suspend fun addParty(p:Party)=db.partyDao().insert(p)
 suspend fun addTxn(t:StockTransaction)=db.txnDao().insert(t)
 suspend fun addOrder(o:OrderDoc)=db.orderDao().insert(o)
 suspend fun addCategory(c:Category)=db.masterDao().insertCategory(c)
 suspend fun addWarehouse(w:Warehouse)=db.masterDao().insertWarehouse(w)
}
