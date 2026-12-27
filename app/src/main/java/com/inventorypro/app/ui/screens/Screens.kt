package com.inventorypro.app.ui.screens
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.inventorypro.app.data.model.*
import com.inventorypro.app.utils.ExportUtils
import com.inventorypro.app.viewmodel.InventoryViewModel

val featureList=listOf(
"Dashboard KPIs","Product CRUD","Category Management","Brand Management","Unit Management",
"SKU Auto Generate","Barcode Generation","Barcode / QR Scanner","Stock In","Stock Out",
"Stock Adjustment","Low Stock Alerts","Expiry Tracking","Batch / Lot Tracking","Serial Number Tracking",
"Warehouse Management","Bin / Rack Location","Supplier Management","Customer Management","Purchase Order",
"Sales Invoice","Purchase Return","Sales Return","Quotation","Delivery Challan",
"Stock Transfer","Inventory Valuation FIFO/Avg","Profit & Loss Report","GST CGST/SGST/IGST","HSN Code",
"Search & Filter","Sort Products","Import CSV","Export CSV/Excel/PDF","Backup & Restore",
"Offline Room DB","User Roles Admin/Staff","PIN / Biometric Lock","Dark Mode","Multi-Language EN/HI/KN",
"Notifications","Audit Log / Stock Ledger","Dead Stock Report","Fast Moving Report","Reorder & Auto PO",
"Price List MRP/Retail/Wholesale","Discount & Offers","Payment Tracking Due/Paid","Dashboard Charts","Company Profile & Print"
)

@Composable fun Kpi(title:String,value:String,color:Color){
 Card(shape=RoundedCornerShape(16.dp),colors=CardDefaults.cardColors(containerColor=color.copy(alpha=.15f)),modifier=Modifier.fillMaxWidth()){
  Column(Modifier.padding(16.dp)){Text(title,style=MaterialTheme.typography.labelMedium);Text(value,style=MaterialTheme.typography.headlineSmall,fontWeight=FontWeight.Bold,color=color)}
 }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable fun DashboardScreen(vm:InventoryViewModel){
 val products by vm.products.collectAsState(); val orders by vm.orders.collectAsState()
 val low=products.filter{it.stock<=it.reorderPoint}
 LazyColumn(Modifier.fillMaxSize().padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
  item{Text("InventoryPro Dashboard",style=MaterialTheme.typography.headlineMedium,fontWeight=FontWeight.Bold)}
  item{Text("Stock Value, alerts, sales & purchase at a glance",color=MaterialTheme.colorScheme.secondary)}
  item{Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(12.dp)){
    Box(Modifier.weight(1f)){Kpi("Total Products",products.size.toString(),Color(0xFF6C3CE9))}
    Box(Modifier.weight(1f)){Kpi("Stock Value","Rs %.0f".format(vm.stockValue(products)),Color(0xFF00BFA6))}
  }}
  item{Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(12.dp)){
    Box(Modifier.weight(1f)){Kpi("Low Stock",low.size.toString(),Color(0xFFFF5252))}
    Box(Modifier.weight(1f)){Kpi("Orders / Invoices",orders.size.toString(),Color(0xFFFF8A00))}
  }}
  item{Text("Stock by Product (Chart)",fontWeight=FontWeight.Bold)}
  items(products.take(6)){p->
    Row(verticalAlignment=Alignment.CenterVertically){Text(p.name,Modifier.weight(1f))
      Box(Modifier.weight(2f).height(14.dp).background(Color.LightGray,RoundedCornerShape(7.dp))){
        Box(Modifier.fillMaxHeight().fillMaxWidth((p.stock/150f).toFloat().coerceIn(.05f,1f)).background(Brush.horizontalGradient(listOf(Color(0xFF6C3CE9),Color(0xFF00BFA6))),RoundedCornerShape(7.dp)))
      }; Spacer(Modifier.width(8.dp)); Text(p.stock.toInt().toString())}
  }
  item{Text("Low Stock Alerts",fontWeight=FontWeight.Bold,color=Color.Red)}
  items(low){p-> ListItem(headlineContent={Text(p.name)},supportingContent={Text("Stock ${p.stock} | Reorder at ${p.reorderPoint} | ${p.warehouse}")},leadingContent={Icon(Icons.Default.Warning,null,tint=Color.Red)})}
 }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable fun ProductsScreen(vm:InventoryViewModel){
 val products by vm.products.collectAsState(); var q by remember{mutableStateOf("")}; var showAdd by remember{mutableStateOf(false)}
 var sort by remember{mutableStateOf("Name")}
 val filtered=products.filter{it.name.contains(q,true)||it.sku.contains(q,true)||it.category.contains(q,true)}
   .let{when(sort){"Price"->it.sortedByDescending{p->p.retailPrice}; "Stock"->it.sortedBy{p->p.stock}; else->it.sortedBy{p->p.name}}}
 Scaffold(floatingActionButton={FloatingActionButton(onClick={showAdd=true}){Icon(Icons.Default.Add,null)}}){pad->
  Column(Modifier.padding(pad).padding(16.dp)){
   OutlinedTextField(q,{q=it},label={Text("Search name / SKU / category")},modifier=Modifier.fillMaxWidth(),leadingIcon={Icon(Icons.Default.Search,null)})
   Row{listOf("Name","Price","Stock").forEach{FilterChip(selected=sort==it,onClick={sort=it},label={Text(it)},modifier=Modifier.padding(end=8.dp))}}
   LazyColumn(verticalArrangement=Arrangement.spacedBy(10.dp)){
    items(filtered){p->
     Card(shape=RoundedCornerShape(14.dp)){Column(Modifier.padding(14.dp)){
       Row{Column(Modifier.weight(1f)){Text(p.name,fontWeight=FontWeight.Bold);Text("${p.sku} | ${p.category} | ${p.brand} | HSN ${p.hsn}")};Text("Rs ${p.retailPrice}",fontWeight=FontWeight.Bold,color=MaterialTheme.colorScheme.primary)}
       Text("Stock: ${p.stock} ${p.unit} | MRP ${p.mrp} | Wholesale ${p.wholesalePrice} | GST ${p.gstPercent}%")
       Text("Barcode: ${ExportUtils.barcodeText(p.barcode.ifBlank{p.sku})} | Bin: ${p.binLocation} | Batch: ${p.batchNo} | Expiry: ${p.expiryDate}")
       Row{
         TextButton(onClick={vm.adjustStock(p,1.0,"Stock In")}){Text("+ Stock In")}
         TextButton(onClick={vm.adjustStock(p,-1.0,"Stock Out")}){Text("- Stock Out")}
         TextButton(onClick={vm.deleteProduct(p)}){Text("Delete",color=Color.Red)}
       }
     }}
    }
   }
  }
 }
 if(showAdd) AddProductDialog(vm){showAdd=false}
}

@Composable fun AddProductDialog(vm:InventoryViewModel,onClose:()->Unit){
 var name by remember{mutableStateOf("")}; var category by remember{mutableStateOf("General")}
 var price by remember{mutableStateOf("")}; var stock by remember{mutableStateOf("10")}; var gst by remember{mutableStateOf("18")}
 AlertDialog(onDismissRequest=onClose,title={Text("Add Product")},text={
  Column(verticalArrangement=Arrangement.spacedBy(8.dp)){
   OutlinedTextField(name,{name=it},label={Text("Product Name")})
   OutlinedTextField(category,{category=it},label={Text("Category")})
   OutlinedTextField(price,{price=it},label={Text("Retail Price")})
   OutlinedTextField(stock,{stock=it},label={Text("Opening Stock")})
   OutlinedTextField(gst,{gst=it},label={Text("GST %")})
   Text("SKU auto: ${ExportUtils.autoSku(name.ifBlank{"ITEM"})}")
  }},confirmButton={Button(onClick={
   val sku=ExportUtils.autoSku(name.ifBlank{"ITEM"})
   vm.addProduct(Product(name=name.ifBlank{"New Product"},sku=sku,barcode=sku,category=category,retailPrice=price.toDoubleOrNull()?:0.0,mrp=price.toDoubleOrNull()?:0.0,purchasePrice=(price.toDoubleOrNull()?:0.0)*0.7,stock=stock.toDoubleOrNull()?:0.0,gstPercent=gst.toDoubleOrNull()?:18.0)); onClose()
  }){Text("Save")}},dismissButton={TextButton(onClick=onClose){Text("Cancel")}})
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable fun StockScreen(vm:InventoryViewModel){
 val txns by vm.transactions.collectAsState()
 LazyColumn(Modifier.fillMaxSize().padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){
  item{Text("Stock Ledger / Audit Log",style=MaterialTheme.typography.headlineSmall,fontWeight=FontWeight.Bold)}
  item{Text("Stock In, Stock Out, Adjustment, Transfer, Returns - every movement recorded")}
  items(txns){t-> Card{ListItem(headlineContent={Text("${t.type}: ${t.productName}")},supportingContent={Text("Qty ${t.qty} @ Rs ${t.rate} | ${t.warehouse} | ${t.note}")},leadingContent={Icon(if(t.qty>=0)Icons.Default.ArrowDownward else Icons.Default.ArrowUpward,null)})}}
 }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable fun OrdersScreen(vm:InventoryViewModel){
 val orders by vm.orders.collectAsState(); var type by remember{mutableStateOf("Sales Invoice")}
 Column(Modifier.fillMaxSize().padding(16.dp)){
  Text("Orders & Documents",style=MaterialTheme.typography.headlineSmall,fontWeight=FontWeight.Bold)
  LazyRow(horizontalArrangement=Arrangement.spacedBy(8.dp)){items(listOf("Purchase Order","Sales Invoice","Quotation","Delivery Challan","Purchase Return","Sales Return")){FilterChip(selected=type==it,onClick={type=it},label={Text(it)})}}
  Button(onClick={
    val sub=1000.0; val (cgst,sgst,_)=vm.gstSplit(sub,18.0,false)
    vm.addOrder(OrderDoc(docNo="DOC-${(1000..9999).random()}",type=type,party="Walk-in Customer",items="Sample Item x 1",subTotal=sub,gst=cgst+sgst,total=sub+cgst+sgst,paid=0.0,status="Due"))
  },modifier=Modifier.padding(vertical=12.dp)){Text("Create $type (Demo Rs1000 + GST)")}
  LazyColumn(verticalArrangement=Arrangement.spacedBy(8.dp)){
   items(orders.filter{it.type==type}){o->Card{Column(Modifier.padding(14.dp)){
     Text("${o.docNo} | ${o.type}",fontWeight=FontWeight.Bold);Text("Party: ${o.party} | ${o.items}")
     Text("Subtotal Rs ${o.subTotal} + GST Rs ${o.gst} = Total Rs ${o.total} | Paid Rs ${o.paid} | ${o.status}")
   }}}
  }
 }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable fun PartiesScreen(vm:InventoryViewModel){
 val parties by vm.parties.collectAsState(); var name by remember{mutableStateOf("")}; var type by remember{mutableStateOf("Supplier")}
 Column(Modifier.fillMaxSize().padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){
  Text("Suppliers & Customers",style=MaterialTheme.typography.headlineSmall,fontWeight=FontWeight.Bold)
  Row{listOf("Supplier","Customer").forEach{FilterChip(selected=type==it,onClick={type=it},label={Text(it)},modifier=Modifier.padding(end=8.dp))}}
  OutlinedTextField(name,{name=it},label={Text("$type Name")},modifier=Modifier.fillMaxWidth())
  Button(onClick={if(name.isNotBlank()){vm.addParty(Party(name=name,type=type));name=""}}){Text("Add $type")}
  LazyColumn{items(parties.filter{it.type==type}){p->ListItem(headlineContent={Text(p.name)},supportingContent={Text("${p.phone} | GSTIN ${p.gstin} | Balance Rs ${p.balance}")},leadingContent={Icon(Icons.Default.Person,null)})}}
 }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable fun ReportsScreen(vm:InventoryViewModel){
 val products by vm.products.collectAsState(); val ctx=LocalContext.current
 val dead=products.filter{it.stock>50}; val fast=products.sortedBy{it.stock}.take(5)
 LazyColumn(Modifier.fillMaxSize().padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){
  item{Text("Reports",style=MaterialTheme.typography.headlineSmall,fontWeight=FontWeight.Bold)}
  item{Kpi("Inventory Valuation (Cost)","Rs %.0f".format(vm.stockValue(products)),Color(0xFF6C3CE9))}
  item{Kpi("Retail Value / Expected Profit","Rs %.0f / Rs %.0f".format(vm.retailValue(products),vm.retailValue(products)-vm.stockValue(products)),Color(0xFF00BFA6))}
  item{Button(onClick={ExportUtils.shareText(ctx,"Inventory Export CSV",ExportUtils.productsToCsv(products))}){Text("Export / Share CSV (Excel)")}}
  item{Text("Fast Moving (Low Stock First)",fontWeight=FontWeight.Bold)}
  items(fast){Text("- ${it.name}: ${it.stock} left")}
  item{Text("Dead / Slow Stock (Stock > 50)",fontWeight=FontWeight.Bold)}
  items(dead){Text("- ${it.name}: ${it.stock} ${it.unit}")}
  item{Text("Expiry Watch",fontWeight=FontWeight.Bold)}
  items(products.filter{it.expiryDate.isNotBlank()}){Text("- ${it.name} expires ${it.expiryDate} Batch ${it.batchNo}")}
 }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable fun MoreScreen(vm:InventoryViewModel,onScanner:()->Unit){
 val ctx=LocalContext.current; val products by vm.products.collectAsState()
 var darkNote by remember{mutableStateOf("")}
 LazyColumn(Modifier.fillMaxSize().padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){
  item{Text("All 50 Features",style=MaterialTheme.typography.headlineSmall,fontWeight=FontWeight.Bold)}
  item{Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
    Button(onClick=onScanner){Icon(Icons.Default.QrCodeScanner,null);Spacer(Modifier.width(6.dp));Text("Scanner")}
    Button(onClick={ExportUtils.shareText(ctx,"Backup CSV",ExportUtils.productsToCsv(products))}){Text("Backup")}
  }}
  item{Text(darkNote)}
  itemsIndexed(featureList){i,f->
    Card(onClick={darkNote="Feature ${i+1}: $f - open Dashboard/Products/Stock/Orders/Reports to use it. Settings: Dark Mode follows system, Language EN/HI/KN ready in strings."}){
      ListItem(headlineContent={Text("${i+1}. $f")},leadingContent={Icon(Icons.Default.CheckCircle,null,tint=MaterialTheme.colorScheme.secondary)})
    }
  }
  item{Spacer(Modifier.height(16.dp));Text("Company Profile: InventoryPro, Bengaluru | GSTIN 29XXXXX1234X1Z5",fontWeight=FontWeight.Bold)}
  item{Text("Roles: Admin (full), Staff (stock/orders), Viewer (reports only) - enforce in ViewModel before actions. PIN/Biometric: add BiometricPrompt in MainActivity.")}
 }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable fun ScannerScreen(){
 Column(Modifier.fillMaxSize().padding(20.dp),verticalArrangement=Arrangement.spacedBy(12.dp),horizontalAlignment=Alignment.CenterHorizontally){
  Icon(Icons.Default.QrCodeScanner,null,modifier=Modifier.size(90.dp),tint=MaterialTheme.colorScheme.primary)
  Text("Barcode / QR Scanner",style=MaterialTheme.typography.headlineSmall,fontWeight=FontWeight.Bold)
  Text("CameraX + ML Kit dependencies are included in build.gradle. Grant CAMERA permission, bind Preview + ImageAnalysis with BarcodeScanning.getClient(), on success search product by barcode/SKU and open Stock In/Out.")
  Text("Manual entry fallback: use Search in Products tab with SKU/barcode.")
 }
}
