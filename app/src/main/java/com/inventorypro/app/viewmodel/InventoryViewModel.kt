package com.inventorypro.app.viewmodel
import android.app.Application
import androidx.lifecycle.*
import com.inventorypro.app.data.local.AppDatabase
import com.inventorypro.app.data.model.*
import com.inventorypro.app.data.repository.InventoryRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class InventoryViewModel(app:Application):AndroidViewModel(app){
 private val repo=InventoryRepository(AppDatabase.get(app))
 val products=repo.products.stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList())
 val parties=repo.parties.stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList())
 val transactions=repo.transactions.stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList())
 val orders=repo.orders.stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList())

 init{ seedIfEmpty() }
 private fun seedIfEmpty(){ viewModelScope.launch{
   // Seed only when user taps Seed in Settings, or first check via products flow
   products.first().let{ if(it.isEmpty()){
     listOf(
      Product(name="A4 Paper Rim",sku="SKU-1001",barcode="8901001",category="Stationery",brand="Classmate",unit="Pcs",hsn="4802",purchasePrice=220.0,mrp=320.0,retailPrice=290.0,wholesalePrice=260.0,stock=120.0,reorderPoint=20.0,binLocation="A-01",gstPercent=12.0),
      Product(name="HP Toner 88A",sku="SKU-1002",barcode="8901002",category="Electronics",brand="HP",unit="Pcs",hsn="8443",purchasePrice=1450.0,mrp=2100.0,retailPrice=1899.0,wholesalePrice=1650.0,stock=4.0,reorderPoint=10.0,binLocation="B-03",gstPercent=18.0),
      Product(name="Rice 25Kg Bag",sku="SKU-1003",barcode="8901003",category="Grocery",brand="India Gate",unit="Bag",hsn="1006",purchasePrice=1180.0,mrp=1450.0,retailPrice=1399.0,wholesalePrice=1280.0,stock=35.0,reorderPoint=10.0,batchNo="B2026-12",expiryDate="2027-06-30",gstPercent=5.0)
     ).forEach{repo.addProduct(it)}
     repo.addParty(Party(name="ABC Suppliers Bengaluru",type="Supplier",phone="9876543210",gstin="29ABCDE1234F1Z5"))
     repo.addParty(Party(name="Walk-in Customer",type="Customer",phone="9000000000"))
     repo.addWarehouse(Warehouse(name="Main Godown",location="Bengaluru"))
     repo.addCategory(Category(name="Stationery")); repo.addCategory(Category(name="Grocery")); repo.addCategory(Category(name="Electronics"))
   }}
 }}
 fun addProduct(p:Product)=viewModelScope.launch{repo.addProduct(p); repo.addTxn(StockTransaction(productName=p.name,type="Stock In",qty=p.stock,rate=p.purchasePrice,note="Opening Stock"))}
 fun deleteProduct(p:Product)=viewModelScope.launch{repo.deleteProduct(p)}
 fun adjustStock(p:Product,delta:Double,type:String,note:String="")=viewModelScope.launch{
   repo.updateProduct(p.copy(stock=(p.stock+delta).coerceAtLeast(0.0)))
   repo.addTxn(StockTransaction(productName=p.name,type=type,qty=delta,rate=p.purchasePrice,note=note))
 }
 fun addParty(p:Party)=viewModelScope.launch{repo.addParty(p)}
 fun addOrder(o:OrderDoc)=viewModelScope.launch{repo.addOrder(o)}
 fun addCategory(name:String)=viewModelScope.launch{repo.addCategory(Category(name=name))}
 fun addWarehouse(name:String)=viewModelScope.launch{repo.addWarehouse(Warehouse(name=name))}
 // Business logic helpers: GST, Valuation, Reorder
 fun gstSplit(amount:Double,gstPercent:Double,interState:Boolean):Triple<Double,Double,Double>{
   val tax=amount*gstPercent/100; return if(interState) Triple(0.0,0.0,tax) else Triple(tax/2,tax/2,0.0)
 }
 fun stockValue(list:List<Product>)=list.sumOf{it.stock*it.purchasePrice}
 fun retailValue(list:List<Product>)=list.sumOf{it.stock*it.retailPrice}
}
