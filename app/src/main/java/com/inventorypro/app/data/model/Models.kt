package com.inventorypro.app.data.model
import androidx.room.*

@Entity(tableName="products")
data class Product(
 @PrimaryKey(autoGenerate=true) val id:Int=0,
 val name:String, val sku:String, val barcode:String="", val category:String="General",
 val brand:String="", val unit:String="Pcs", val hsn:String="",
 val purchasePrice:Double=0.0, val mrp:Double=0.0, val retailPrice:Double=0.0, val wholesalePrice:Double=0.0,
 val stock:Double=0.0, val reorderPoint:Double=5.0, val warehouse:String="Main Godown",
 val binLocation:String="", val batchNo:String="", val serialNo:String="",
 val expiryDate:String="", val gstPercent:Double=18.0, val supplierName:String=""
)
@Entity(tableName="categories") data class Category(@PrimaryKey(autoGenerate=true) val id:Int=0,val name:String)
@Entity(tableName="parties") data class Party(@PrimaryKey(autoGenerate=true) val id:Int=0,val name:String,val type:String,val phone:String="",val gstin:String="",val address:String="",val balance:Double=0.0)
@Entity(tableName="transactions") data class StockTransaction(@PrimaryKey(autoGenerate=true) val id:Int=0,val productName:String,val type:String,val qty:Double,val rate:Double=0.0,val party:String="",val warehouse:String="Main Godown",val note:String="",val date:Long=System.currentTimeMillis())
@Entity(tableName="orders") data class OrderDoc(@PrimaryKey(autoGenerate=true) val id:Int=0,val docNo:String,val type:String,val party:String,val items:String,val subTotal:Double,val gst:Double,val discount:Double=0.0,val total:Double,val paid:Double=0.0,val status:String="Pending",val date:Long=System.currentTimeMillis())
@Entity(tableName="warehouses") data class Warehouse(@PrimaryKey(autoGenerate=true) val id:Int=0,val name:String,val location:String="")
