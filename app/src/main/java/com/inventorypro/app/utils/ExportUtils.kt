package com.inventorypro.app.utils
import android.content.Context
import android.content.Intent
import com.inventorypro.app.data.model.Product
object ExportUtils{
 fun productsToCsv(list:List<Product>):String{
  val sb=StringBuilder("SKU,Name,Category,Brand,Unit,HSN,Stock,Purchase,MRP,Retail,GST%\n")
  list.forEach{sb.append("${it.sku},${it.name},${it.category},${it.brand},${it.unit},${it.hsn},${it.stock},${it.purchasePrice},${it.mrp},${it.retailPrice},${it.gstPercent}\n")}
  return sb.toString()
 }
 fun shareText(ctx:Context,title:String,text:String){
  val i=Intent(Intent.ACTION_SEND).apply{type="text/plain";putExtra(Intent.EXTRA_SUBJECT,title);putExtra(Intent.EXTRA_TEXT,text)}
  ctx.startActivity(Intent.createChooser(i,title))
 }
 fun autoSku(name:String)= "SKU-"+name.filter{it.isLetterOrDigit()}.take(4).uppercase()+"-"+(1000..9999).random()
 fun barcodeText(sku:String)="*"+sku+"*" // Code39 style display, print/share ready
}
